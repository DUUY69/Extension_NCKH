package com.paperapi.paper_api.service;

import com.paperapi.paper_api.entity.PaperStatus;
import com.paperapi.paper_api.repository.KeywordRepository;
import com.paperapi.paper_api.repository.PaperRepository;
import com.paperapi.paper_api.repository.ResearchFieldRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatsService {

	private final PaperRepository paperRepository;
	private final KeywordRepository keywordRepository;
	private final ResearchFieldRepository researchFieldRepository;

	public StatsService(PaperRepository paperRepository,
	                    KeywordRepository keywordRepository,
	                    ResearchFieldRepository researchFieldRepository) {
		this.paperRepository = paperRepository;
		this.keywordRepository = keywordRepository;
		this.researchFieldRepository = researchFieldRepository;
	}

	@Transactional(readOnly = true)
	public List<Map<String, Object>> getPapersByStatus() {
		List<Map<String, Object>> result = new ArrayList<>();
		for (PaperStatus status : PaperStatus.values()) {
			long count = paperRepository.countByStatus(status);
			Map<String, Object> item = new HashMap<>();
			item.put("status", status.name());
			item.put("count", count);
			result.add(item);
		}
		return result;
	}

	@Transactional(readOnly = true)
	public List<Map<String, Object>> getPapersByYear() {
		List<com.paperapi.paper_api.entity.Paper> papers = paperRepository.findAll();
		if (papers.isEmpty()) {
			return new ArrayList<>();
		}
		return papers.stream()
				.filter(p -> p.getPublicationYear() != null)
				.collect(Collectors.groupingBy(
						paper -> paper.getPublicationYear(),
						Collectors.counting()
				))
				.entrySet().stream()
				.map(entry -> {
					Map<String, Object> item = new HashMap<>();
					item.put("year", entry.getKey());
					item.put("count", entry.getValue());
					return item;
				})
				.sorted((a, b) -> Integer.compare((Integer) a.get("year"), (Integer) b.get("year")))
				.collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	public List<Map<String, Object>> getCitationDistribution() {
		List<com.paperapi.paper_api.entity.Paper> papers = paperRepository.findAll();
		
		// Define ranges: 0-10, 11-50, 51-100, 101-500, 501-1000, 1001+
		Map<String, Long> ranges = new LinkedHashMap<>();
		ranges.put("0-10", 0L);
		ranges.put("11-50", 0L);
		ranges.put("51-100", 0L);
		ranges.put("101-500", 0L);
		ranges.put("501-1000", 0L);
		ranges.put("1001+", 0L);

		for (com.paperapi.paper_api.entity.Paper paper : papers) {
			if (paper == null) continue;
			Long citations = paper.getCitationCount() != null ? paper.getCitationCount() : 0L;
			if (citations <= 10) {
				ranges.put("0-10", ranges.get("0-10") + 1);
			} else if (citations <= 50) {
				ranges.put("11-50", ranges.get("11-50") + 1);
			} else if (citations <= 100) {
				ranges.put("51-100", ranges.get("51-100") + 1);
			} else if (citations <= 500) {
				ranges.put("101-500", ranges.get("101-500") + 1);
			} else if (citations <= 1000) {
				ranges.put("501-1000", ranges.get("501-1000") + 1);
			} else {
				ranges.put("1001+", ranges.get("1001+") + 1);
			}
		}

		return ranges.entrySet().stream()
				.map(entry -> {
					Map<String, Object> item = new HashMap<>();
					item.put("range", entry.getKey());
					item.put("count", entry.getValue());
					return item;
				})
				.collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	public List<Map<String, Object>> getTopAuthors(int limit) {
		return paperRepository.findAll().stream()
				.flatMap(paper -> paper.getPaperAuthors().stream())
				.filter(pa -> pa.getAuthor() != null)
				.map(pa -> {
					String firstname = pa.getAuthor().getFirstname() != null ? pa.getAuthor().getFirstname() : "";
					String lastname = pa.getAuthor().getLastname() != null ? pa.getAuthor().getLastname() : "";
					return (firstname + " " + lastname).trim();
				})
				.filter(name -> !name.isEmpty())
				.collect(Collectors.groupingBy(
						name -> name,
						Collectors.counting()
				))
				.entrySet().stream()
				.map(entry -> {
					Map<String, Object> item = new HashMap<>();
					item.put("name", entry.getKey());
					item.put("paperCount", entry.getValue());
					return item;
				})
				.sorted((a, b) -> Long.compare((Long) b.get("paperCount"), (Long) a.get("paperCount")))
				.limit(limit)
				.collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	public List<Map<String, Object>> getTopJournals(int limit) {
		return paperRepository.findAll().stream()
				.filter(p -> p.getVolume() != null && p.getVolume().getJournal() != null)
				.map(p -> p.getVolume().getJournal().getTitle())
				.filter(Objects::nonNull)
				.collect(Collectors.groupingBy(
						title -> title,
						Collectors.counting()
				))
				.entrySet().stream()
				.map(entry -> {
					Map<String, Object> item = new HashMap<>();
					item.put("name", entry.getKey());
					item.put("paperCount", entry.getValue());
					return item;
				})
				.sorted((a, b) -> Long.compare((Long) b.get("paperCount"), (Long) a.get("paperCount")))
				.limit(limit)
				.collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	public List<Map<String, Object>> getTrendingKeywords(int limit) {
		return paperRepository.findAll().stream()
				.flatMap(paper -> paper.getKeywords().stream())
				.collect(Collectors.groupingBy(
						keyword -> keyword.getName(),
						Collectors.counting()
				))
				.entrySet().stream()
				.map(entry -> {
					Map<String, Object> item = new HashMap<>();
					item.put("name", entry.getKey());
					item.put("paperCount", entry.getValue());
					return item;
				})
				.sorted((a, b) -> Long.compare((Long) b.get("paperCount"), (Long) a.get("paperCount")))
				.limit(limit)
				.collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	public List<String> getAllKeywords() {
		return keywordRepository.findAll().stream()
				.map(keyword -> keyword.getName())
				.sorted()
				.collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	public List<String> getAllResearchFields() {
		return researchFieldRepository.findAll().stream()
				.map(field -> field.getFieldname())
				.sorted()
				.collect(Collectors.toList());
	}
}

