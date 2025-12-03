package com.paperapi.paper_api.service;

import com.paperapi.paper_api.entity.CrawlHistory;
import com.paperapi.paper_api.entity.CrawlSource;
import com.paperapi.paper_api.repository.CrawlHistoryRepository;
import org.springframework.stereotype.Service;

@Service
public class CrawlHistoryService {

	private final CrawlHistoryRepository repository;

	public CrawlHistoryService(CrawlHistoryRepository repository) {
		this.repository = repository;
	}

	public void logSuccess(CrawlSource source, String doi, String query, String payload) {
		CrawlHistory history = new CrawlHistory();
		history.setSource(source);
		history.setDoi(doi);
		history.setQuery(query);
		history.setSuccess(true);
		history.setRawPayload(payload);
		repository.save(history);
	}

	public void logFailure(CrawlSource source, String doi, String query, String payload, String errorMessage) {
		CrawlHistory history = new CrawlHistory();
		history.setSource(source);
		history.setDoi(doi);
		history.setQuery(query);
		history.setSuccess(false);
		history.setRawPayload(payload);
		history.setErrorMessage(errorMessage);
		repository.save(history);
	}
}

