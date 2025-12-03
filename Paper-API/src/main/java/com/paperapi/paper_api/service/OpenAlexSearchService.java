package com.paperapi.paper_api.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.paperapi.paper_api.dto.OpenAlexSearchResultDTO;
import com.paperapi.paper_api.entity.CrawlSource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class OpenAlexSearchService {

	private static final String OPENALEX_SEARCH_URL = "https://api.openalex.org/works";
	private final RestTemplate restTemplate;
	private final ObjectMapper objectMapper;
	private final CrawlHistoryService crawlHistoryService;

	public OpenAlexSearchService(RestTemplate restTemplate,
	                             ObjectMapper objectMapper,
	                             CrawlHistoryService crawlHistoryService) {
		this.restTemplate = restTemplate;
		this.objectMapper = objectMapper;
		this.crawlHistoryService = crawlHistoryService;
	}

	public List<OpenAlexSearchResultDTO> search(String query,
	                                            String author,
	                                            Integer yearFrom,
	                                            Integer yearTo,
	                                            Integer perPage) {
		if (query == null || query.isBlank()) {
			return Collections.emptyList();
		}

		List<String> filters = new ArrayList<>();
		if (author != null && !author.isBlank()) {
			filters.add("author.search:" + author.trim());
		}
		if (yearFrom != null) {
			filters.add("from_publication_date:" + yearFrom + "-01-01");
		}
		if (yearTo != null) {
			filters.add("to_publication_date:" + yearTo + "-12-31");
		}

		UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(OPENALEX_SEARCH_URL)
				.queryParam("search", query)
				.queryParam("sort", "cited_by_count:desc")
				.queryParam("per-page", perPage != null ? Math.min(perPage, 50) : 25);

		if (!filters.isEmpty()) {
			builder.queryParam("filter", String.join(",", filters));
		}

		String finalUrl = builder.toUriString();
		try {
			ResponseEntity<String> response = restTemplate.getForEntity(finalUrl, String.class);
			if (!response.hasBody() || response.getBody() == null) {
				crawlHistoryService.logFailure(CrawlSource.OPENALEX_SEARCH, null, finalUrl, null, "Empty response");
				return Collections.emptyList();
			}

			JsonNode root = objectMapper.readTree(response.getBody());
			JsonNode results = root.path("results");
			List<OpenAlexSearchResultDTO> dtos = new ArrayList<>();
			if (results.isArray()) {
				for (JsonNode node : results) {
					OpenAlexSearchResultDTO dto = new OpenAlexSearchResultDTO();
					String doi = node.path("doi").asText(null);
					if (doi != null && doi.startsWith("https://doi.org/")) {
						doi = doi.replace("https://doi.org/", "");
					}
					dto.setDoi(doi);
					dto.setTitle(node.path("display_name").asText(null));
					dto.setPublicationYear(node.path("publication_year").isMissingNode() ? null : node.path("publication_year").asInt());
					dto.setCitationCount(node.path("cited_by_count").isMissingNode() ? null : node.path("cited_by_count").asLong());

					List<String> authors = new ArrayList<>();
					JsonNode authorships = node.path("authorships");
					if (authorships.isArray()) {
						for (JsonNode authorship : authorships) {
							String name = authorship.path("author").path("display_name").asText(null);
							if (name != null) {
								authors.add(name);
							}
						}
					}
					dto.setAuthors(authors);

					List<String> concepts = new ArrayList<>();
					JsonNode conceptNodes = node.path("concepts");
					if (conceptNodes.isArray()) {
						for (JsonNode concept : conceptNodes) {
							String name = concept.path("display_name").asText(null);
							if (name != null) {
								concepts.add(name);
							}
						}
					}
					dto.setConcepts(concepts);
					dtos.add(dto);
				}
			}

			crawlHistoryService.logSuccess(CrawlSource.OPENALEX_SEARCH, null, finalUrl, response.getBody());
			return dtos;
		} catch (RestClientException e) {
			crawlHistoryService.logFailure(CrawlSource.OPENALEX_SEARCH, null, finalUrl, null, e.getMessage());
			return Collections.emptyList();
		} catch (Exception e) {
			crawlHistoryService.logFailure(CrawlSource.OPENALEX_SEARCH, null, finalUrl, null, e.getMessage());
			return Collections.emptyList();
		}
	}
}

