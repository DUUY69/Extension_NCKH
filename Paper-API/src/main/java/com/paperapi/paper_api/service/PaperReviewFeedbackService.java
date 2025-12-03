package com.paperapi.paper_api.service;

import com.paperapi.paper_api.dto.CreateReviewFeedbackRequest;
import com.paperapi.paper_api.dto.PaperReviewFeedbackDTO;
import com.paperapi.paper_api.entity.Paper;
import com.paperapi.paper_api.entity.PaperReviewFeedback;
import com.paperapi.paper_api.repository.PaperRepository;
import com.paperapi.paper_api.repository.PaperReviewFeedbackRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaperReviewFeedbackService {

	private final PaperReviewFeedbackRepository repository;
	private final PaperRepository paperRepository;

	public PaperReviewFeedbackService(PaperReviewFeedbackRepository repository,
	                                  PaperRepository paperRepository) {
		this.repository = repository;
		this.paperRepository = paperRepository;
	}

	public PaperReviewFeedback addFeedback(Long paperId, CreateReviewFeedbackRequest request) {
		Paper paper = paperRepository.findById(paperId)
				.orElseThrow(() -> new IllegalArgumentException("Paper not found: " + paperId));
		PaperReviewFeedback feedback = new PaperReviewFeedback();
		feedback.setPaper(paper);
		feedback.setReviewerName(request.getReviewer());
		feedback.setManualScore(request.getManualScore());
		feedback.setComment(request.getComment());
		return repository.save(feedback);
	}

	public PaperReviewFeedbackDTO addFeedbackDTO(Long paperId, CreateReviewFeedbackRequest request) {
		PaperReviewFeedback feedback = addFeedback(paperId, request);
		return toReviewFeedbackDto(feedback);
	}

	private PaperReviewFeedbackDTO toReviewFeedbackDto(PaperReviewFeedback feedback) {
		PaperReviewFeedbackDTO dto = new PaperReviewFeedbackDTO();
		dto.setId(feedback.getId());
		dto.setReviewerName(feedback.getReviewerName());
		dto.setManualScore(feedback.getManualScore());
		dto.setComment(feedback.getComment());
		dto.setCreatedAt(feedback.getCreatedAt());
		return dto;
	}

	public List<PaperReviewFeedback> getLatestFeedback(Long paperId) {
		return repository.findTop20ByPaper_PaperIdOrderByCreatedAtDesc(paperId);
	}
}

