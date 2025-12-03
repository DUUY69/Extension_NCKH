package com.paperapi.paper_api.service;

import com.paperapi.paper_api.entity.Paper;
import com.paperapi.paper_api.entity.PaperReviewLog;
import com.paperapi.paper_api.entity.PaperStatus;
import com.paperapi.paper_api.repository.PaperReviewLogRepository;
import org.springframework.stereotype.Service;

@Service
public class PaperReviewLogService {

	private final PaperReviewLogRepository repository;

	public PaperReviewLogService(PaperReviewLogRepository repository) {
		this.repository = repository;
	}

	public void logStatusChange(Paper paper, PaperStatus oldStatus, PaperStatus newStatus, String reviewer, String note) {
		PaperReviewLog log = new PaperReviewLog();
		log.setPaper(paper);
		log.setOldStatus(oldStatus);
		log.setNewStatus(newStatus);
		log.setReviewerName(reviewer);
		log.setNote(note);
		repository.save(log);
	}
}

