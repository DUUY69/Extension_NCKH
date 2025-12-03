package com.paperapi.paper_api.controller;

import com.paperapi.paper_api.dto.OpenAlexSearchResultDTO;
import com.paperapi.paper_api.service.OpenAlexSearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class OpenAlexSearchController {

	private final OpenAlexSearchService openAlexSearchService;

	public OpenAlexSearchController(OpenAlexSearchService openAlexSearchService) {
		this.openAlexSearchService = openAlexSearchService;
	}

	@GetMapping("/openalex")
	public ResponseEntity<List<OpenAlexSearchResultDTO>> search(
			@RequestParam("query") String query,
			@RequestParam(value = "author", required = false) String author,
			@RequestParam(value = "yearFrom", required = false) Integer yearFrom,
			@RequestParam(value = "yearTo", required = false) Integer yearTo,
			@RequestParam(value = "perPage", required = false) Integer perPage) {
		if (query == null || query.isBlank()) {
			return ResponseEntity.badRequest().build();
		}
		List<OpenAlexSearchResultDTO> results = openAlexSearchService.search(query, author, yearFrom, yearTo, perPage);
		return ResponseEntity.ok(results);
	}
}

