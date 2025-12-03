package com.paperapi.paper_api.controller;

import com.paperapi.paper_api.dto.AdminPaperDTO;
import com.paperapi.paper_api.dto.UpdatePaperStatusRequest;
import com.paperapi.paper_api.entity.PaperStatus;
import com.paperapi.paper_api.service.PaperAdminService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/papers")
public class AdminPaperController {

	private final PaperAdminService paperAdminService;

	public AdminPaperController(PaperAdminService paperAdminService) {
		this.paperAdminService = paperAdminService;
	}

	@GetMapping
	public Page<AdminPaperDTO> listPapers(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "25") int size,
			@RequestParam(required = false) PaperStatus status) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "paperId"));
		return paperAdminService.listPapers(status, pageable);
	}

	@PatchMapping("/{paperId}/status")
	public ResponseEntity<AdminPaperDTO> updateStatus(
			@PathVariable Long paperId,
			@RequestBody UpdatePaperStatusRequest request) {
		if (request.getStatus() == null) {
			return ResponseEntity.badRequest().build();
		}
		AdminPaperDTO updated = paperAdminService.updateStatus(paperId, request.getStatus(), request.getReviewer(), request.getNote());
		return ResponseEntity.ok(updated);
	}
}

