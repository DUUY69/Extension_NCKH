package com.paperapi.paper_api.controller;

import com.paperapi.paper_api.service.StatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

	private final StatsService statsService;

	public StatsController(StatsService statsService) {
		this.statsService = statsService;
	}

	@GetMapping("/papers-by-status")
	public ResponseEntity<List<Map<String, Object>>> getPapersByStatus() {
		return ResponseEntity.ok(statsService.getPapersByStatus());
	}

	@GetMapping("/papers-by-year")
	public ResponseEntity<List<Map<String, Object>>> getPapersByYear() {
		return ResponseEntity.ok(statsService.getPapersByYear());
	}

	@GetMapping("/citation-distribution")
	public ResponseEntity<List<Map<String, Object>>> getCitationDistribution() {
		return ResponseEntity.ok(statsService.getCitationDistribution());
	}

	@GetMapping("/top-authors")
	public ResponseEntity<List<Map<String, Object>>> getTopAuthors(
			@RequestParam(defaultValue = "10") int limit) {
		return ResponseEntity.ok(statsService.getTopAuthors(limit));
	}

	@GetMapping("/top-journals")
	public ResponseEntity<List<Map<String, Object>>> getTopJournals(
			@RequestParam(defaultValue = "10") int limit) {
		return ResponseEntity.ok(statsService.getTopJournals(limit));
	}

	@GetMapping("/trending-keywords")
	public ResponseEntity<List<Map<String, Object>>> getTrendingKeywords(
			@RequestParam(defaultValue = "10") int limit) {
		return ResponseEntity.ok(statsService.getTrendingKeywords(limit));
	}

	@GetMapping("/all-keywords")
	public ResponseEntity<List<String>> getAllKeywords() {
		return ResponseEntity.ok(statsService.getAllKeywords());
	}

	@GetMapping("/all-research-fields")
	public ResponseEntity<List<String>> getAllResearchFields() {
		return ResponseEntity.ok(statsService.getAllResearchFields());
	}
}

