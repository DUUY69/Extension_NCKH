package com.paperapi.paper_api.service;

import com.paperapi.paper_api.dto.AdminPaperDTO;
import com.paperapi.paper_api.entity.Paper;
import com.paperapi.paper_api.entity.PaperStatus;
import com.paperapi.paper_api.repository.PaperRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PaperAdminService {

	private final PaperRepository paperRepository;
	private final PaperReviewLogService paperReviewLogService;

	public PaperAdminService(PaperRepository paperRepository, PaperReviewLogService paperReviewLogService) {
		this.paperRepository = paperRepository;
		this.paperReviewLogService = paperReviewLogService;
	}

	public Page<AdminPaperDTO> listPapers(PaperStatus status, Pageable pageable) {
		Page<Paper> page = status != null ? paperRepository.findAllByStatus(status, pageable)
				: paperRepository.findAll(pageable);
		return page.map(this::toDto);
	}

	public AdminPaperDTO updateStatus(Long paperId, PaperStatus status, String reviewer, String note) {
		Paper paper = paperRepository.findById(paperId)
				.orElseThrow(() -> new IllegalArgumentException("Paper not found: " + paperId));
		PaperStatus oldStatus = paper.getStatus();
		paper.setStatus(status);
		Paper saved = paperRepository.save(paper);
		paperReviewLogService.logStatusChange(saved, oldStatus, status, reviewer, note);
		return toDto(saved);
	}

	private AdminPaperDTO toDto(Paper paper) {
		AdminPaperDTO dto = new AdminPaperDTO();
		dto.setPaperId(paper.getPaperId());
		dto.setTitle(paper.getTitle());
		dto.setDoi(paper.getDoi());
		dto.setPublicationDate(paper.getPublicationDate());
		dto.setCitationCount(paper.getCitationCount());
		dto.setStatus(paper.getStatus());
		if (paper.getVolume() != null && paper.getVolume().getJournal() != null) {
			dto.setJournalName(paper.getVolume().getJournal().getTitle());
		}
		if (paper.getConference() != null) {
			dto.setConferenceName(paper.getConference().getName());
		}
		return dto;
	}
}

