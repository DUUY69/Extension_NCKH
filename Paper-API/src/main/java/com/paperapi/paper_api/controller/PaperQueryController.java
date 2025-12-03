package com.paperapi.paper_api.controller;

import com.paperapi.paper_api.dto.CreateReviewFeedbackRequest;
import com.paperapi.paper_api.dto.PaperDetailDTO;
import com.paperapi.paper_api.dto.PaperListItemDTO;
import com.paperapi.paper_api.dto.PaperReviewFeedbackDTO;
import com.paperapi.paper_api.dto.UpdatePaperRequest;
import com.paperapi.paper_api.entity.PaperStatus;
import com.paperapi.paper_api.service.PaperQueryService;
import com.paperapi.paper_api.service.PaperReviewFeedbackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/papers")
public class PaperQueryController {

	private final PaperQueryService paperQueryService;
	private final PaperReviewFeedbackService paperReviewFeedbackService;

	public PaperQueryController(PaperQueryService paperQueryService,
	                            PaperReviewFeedbackService paperReviewFeedbackService) {
		this.paperQueryService = paperQueryService;
		this.paperReviewFeedbackService = paperReviewFeedbackService;
	}

	@GetMapping("/query")
	public Page<PaperListItemDTO> query(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "25") int size,
			@RequestParam(required = false) String q,
			@RequestParam(required = false) PaperStatus status,
			@RequestParam(required = false) Integer yearFrom,
			@RequestParam(required = false) Integer yearTo,
			@RequestParam(required = false) Long minCitations,
			@RequestParam(required = false) Long maxCitations,
			@RequestParam(required = false) String keyword,
			@RequestParam(required = false) String author,
			@RequestParam(required = false) String field) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "paperId"));
		return paperQueryService.queryPapers(q, status, yearFrom, yearTo, minCitations,
				maxCitations, keyword, author, field, pageable);
	}

	@GetMapping("/{paperId}")
	public ResponseEntity<PaperDetailDTO> detail(@PathVariable Long paperId) {
		return ResponseEntity.ok(paperQueryService.getPaperDetail(paperId));
	}

	// Alias endpoint dành riêng cho FE để tránh nhầm với các mapping khác
	@GetMapping("/detail/{paperId}")
	public ResponseEntity<PaperDetailDTO> detailAlias(@PathVariable Long paperId) {
		return detail(paperId);
	}

	@PatchMapping("/{paperId}")
	public ResponseEntity<PaperDetailDTO> update(@PathVariable Long paperId,
	                                             @RequestBody UpdatePaperRequest request) {
		return ResponseEntity.ok(paperQueryService.updatePaper(paperId, request));
	}

	@PostMapping("/{paperId}/feedback")
	public ResponseEntity<PaperReviewFeedbackDTO> addFeedback(@PathVariable Long paperId,
	                                                          @RequestBody CreateReviewFeedbackRequest request) {
		return ResponseEntity.ok(paperReviewFeedbackService.addFeedbackDTO(paperId, request));
	}

	@GetMapping("/{paperId}/related")
	public ResponseEntity<java.util.List<PaperListItemDTO>> related(@PathVariable Long paperId,
	                                                                 @RequestParam(defaultValue = "10") int limit) {
		return ResponseEntity.ok(paperQueryService.findRelatedPapers(paperId, limit));
	}
}

