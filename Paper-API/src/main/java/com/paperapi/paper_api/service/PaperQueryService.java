package com.paperapi.paper_api.service;

import com.paperapi.paper_api.dto.PaperDetailDTO;
import com.paperapi.paper_api.dto.PaperListItemDTO;
import com.paperapi.paper_api.dto.PaperQualitySnapshotDTO;
import com.paperapi.paper_api.dto.PaperReviewFeedbackDTO;
import com.paperapi.paper_api.dto.UpdatePaperRequest;
import com.paperapi.paper_api.entity.*;
import com.paperapi.paper_api.repository.KeywordRepository;
import com.paperapi.paper_api.repository.PaperQualitySnapshotRepository;
import com.paperapi.paper_api.repository.PaperRepository;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PaperQueryService {

	private final PaperRepository paperRepository;
	private final MetadataService metadataService;
	private final PaperReviewLogService paperReviewLogService;
	private final KeywordRepository keywordRepository;
	private final PaperQualitySnapshotRepository paperQualitySnapshotRepository;
	private final PaperReviewFeedbackService paperReviewFeedbackService;

	public PaperQueryService(PaperRepository paperRepository,
	                         MetadataService metadataService,
	                         PaperReviewLogService paperReviewLogService,
	                         KeywordRepository keywordRepository,
	                         PaperQualitySnapshotRepository paperQualitySnapshotRepository,
	                         PaperReviewFeedbackService paperReviewFeedbackService) {
		this.paperRepository = paperRepository;
		this.metadataService = metadataService;
		this.paperReviewLogService = paperReviewLogService;
		this.keywordRepository = keywordRepository;
		this.paperQualitySnapshotRepository = paperQualitySnapshotRepository;
		this.paperReviewFeedbackService = paperReviewFeedbackService;
	}

	public Page<PaperListItemDTO> queryPapers(String q,
	                                          PaperStatus status,
	                                          Integer yearFrom,
	                                          Integer yearTo,
	                                          Long minCitations,
	                                          Long maxCitations,
	                                          String keyword,
	                                          String author,
	                                          String field,
	                                          Pageable pageable) {
		Specification<Paper> spec = buildSpecification(q, status, yearFrom, yearTo,
				minCitations, maxCitations, keyword, author, field);
		Page<Paper> page = paperRepository.findAll(spec, pageable);
		return page.map(this::toListItemDto);
	}

	public PaperDetailDTO getPaperDetail(Long id) {
		Paper paper = paperRepository.findByIdWithRelations(id)
				.orElseThrow(() -> new NoSuchElementException("Paper not found: " + id));
		PaperDetailDTO dto = toDetailDto(paper);
		dto.setFilteredAnalysis(metadataService.filterPaperInfo(paper.getPaperId()));
		dto.setSnapshots(paperQualitySnapshotRepository.findTop5ByPaper_PaperIdOrderByCreatedAtDesc(id)
				.stream()
				.map(this::toQualitySnapshotDto)
				.collect(Collectors.toList()));
		dto.setReviewFeedback(paperReviewFeedbackService.getLatestFeedback(id)
				.stream()
				.map(this::toReviewFeedbackDto)
				.collect(Collectors.toList()));
		return dto;
	}

	public PaperDetailDTO updatePaper(Long id, UpdatePaperRequest request) {
		Paper paper = paperRepository.findByIdWithRelations(id)
				.orElseThrow(() -> new NoSuchElementException("Paper not found: " + id));

		if (request.getTitle() != null)
			paper.setTitle(request.getTitle());
		if (request.getAbstractText() != null)
			paper.setAbstractText(request.getAbstractText());
		if (request.getPdfUrl() != null)
			paper.setPdfUrl(request.getPdfUrl());
		if (request.getPublicationDate() != null)
			paper.setPublicationDate(request.getPublicationDate());
		if (request.getPublicationYear() != null)
			paper.setPublicationYear(request.getPublicationYear());
		if (request.getCitationCount() != null)
			paper.setCitationCount(request.getCitationCount());

		if (request.getKeywords() != null) {
			Set<Keyword> keywords = new HashSet<>();
			for (String name : request.getKeywords()) {
				if (name == null || name.isBlank())
					continue;
				String normalized = name.trim();
				var existing = keywordRepository.findByNameIgnoreCase(normalized);
				if (existing.isPresent()) {
					keywords.add(existing.get());
				} else {
					Keyword keyword = new Keyword();
					keyword.setName(normalized);
					keywords.add(keywordRepository.save(keyword));
				}
			}
			paper.setKeywords(keywords);
		}

		if (request.getStatus() != null) {
			PaperStatus oldStatus = paper.getStatus();
			paper.setStatus(request.getStatus());
			paperReviewLogService.logStatusChange(paper, oldStatus, request.getStatus(),
					request.getReviewer(), request.getNote());
		}

		Paper saved = paperRepository.save(paper);
		PaperDetailDTO dto = toDetailDto(saved);
		dto.setFilteredAnalysis(metadataService.filterPaperInfo(saved.getPaperId()));
		dto.setSnapshots(paperQualitySnapshotRepository.findTop5ByPaper_PaperIdOrderByCreatedAtDesc(saved.getPaperId())
				.stream()
				.map(this::toQualitySnapshotDto)
				.collect(Collectors.toList()));
		dto.setReviewFeedback(paperReviewFeedbackService.getLatestFeedback(saved.getPaperId())
				.stream()
				.map(this::toReviewFeedbackDto)
				.collect(Collectors.toList()));
		return dto;
	}

	private Specification<Paper> buildSpecification(String q,
	                                                PaperStatus status,
	                                                Integer yearFrom,
	                                                Integer yearTo,
	                                                Long minCitations,
	                                                Long maxCitations,
	                                                String keyword,
	                                                String author,
	                                                String field) {
		return (root, query, cb) -> {
			query.distinct(true);
			List<Predicate> predicates = new ArrayList<>();

			if (q != null && !q.isBlank()) {
				predicates.add(cb.like(cb.lower(root.get("title")), "%" + q.toLowerCase() + "%"));
			}
			if (status != null) {
				predicates.add(cb.equal(root.get("status"), status));
			}
			if (yearFrom != null) {
				predicates.add(cb.greaterThanOrEqualTo(root.get("publicationYear"), yearFrom));
			}
			if (yearTo != null) {
				predicates.add(cb.lessThanOrEqualTo(root.get("publicationYear"), yearTo));
			}
			if (minCitations != null) {
				predicates.add(cb.greaterThanOrEqualTo(root.get("citationCount"), minCitations));
			}
			if (maxCitations != null) {
				predicates.add(cb.lessThanOrEqualTo(root.get("citationCount"), maxCitations));
			}
			if (keyword != null && !keyword.isBlank()) {
				Join<Paper, Keyword> keywordJoin = root.join("keywords", JoinType.LEFT);
				predicates.add(cb.like(cb.lower(keywordJoin.get("name")), "%" + keyword.toLowerCase() + "%"));
			}
			if (author != null && !author.isBlank()) {
				Join<Paper, PaperAuthor> authorJoin = root.join("paperAuthors", JoinType.LEFT);
				Join<PaperAuthor, Author> authorEntity = authorJoin.join("author", JoinType.LEFT);
				Predicate firstName = cb.like(cb.lower(authorEntity.get("firstname")), "%" + author.toLowerCase() + "%");
				Predicate lastName = cb.like(cb.lower(authorEntity.get("lastname")), "%" + author.toLowerCase() + "%");
				predicates.add(cb.or(firstName, lastName));
			}
			if (field != null && !field.isBlank()) {
				Join<Paper, PaperField> fieldJoin = root.join("paperFields", JoinType.LEFT);
				Join<PaperField, ResearchField> researchFieldJoin = fieldJoin.join("researchField", JoinType.LEFT);
				predicates.add(cb.like(cb.lower(researchFieldJoin.get("fieldname")), "%" + field.toLowerCase() + "%"));
			}

			return cb.and(predicates.toArray(new Predicate[0]));
		};
	}

	private PaperListItemDTO toListItemDto(Paper paper) {
		PaperListItemDTO dto = new PaperListItemDTO();
		dto.setPaperId(paper.getPaperId());
		dto.setTitle(paper.getTitle());
		dto.setDoi(paper.getDoi());
		dto.setPublicationDate(paper.getPublicationDate());
		dto.setPublicationYear(paper.getPublicationYear());
		dto.setCitationCount(paper.getCitationCount());
		dto.setStatus(paper.getStatus());
		if (paper.getVolume() != null && paper.getVolume().getJournal() != null) {
			dto.setJournalName(paper.getVolume().getJournal().getTitle());
		}
		if (paper.getConference() != null) {
			dto.setConferenceName(paper.getConference().getName());
		}
		if (paper.getPaperAuthors() != null) {
			dto.setAuthors(paper.getPaperAuthors().stream()
					.sorted(Comparator.comparingInt(PaperAuthor::getAuthorOrder))
					.map(pa -> pa.getAuthor().getFirstname() + " " + pa.getAuthor().getLastname())
					.collect(Collectors.toList()));
		}
		if (paper.getKeywords() != null) {
			dto.setKeywords(paper.getKeywords().stream()
					.map(Keyword::getName)
					.collect(Collectors.toList()));
		}
		return dto;
	}

	private PaperDetailDTO toDetailDto(Paper paper) {
		PaperDetailDTO dto = new PaperDetailDTO();
		dto.setPaperId(paper.getPaperId());
		dto.setTitle(paper.getTitle());
		dto.setAbstractText(paper.getAbstractText());
		dto.setDoi(paper.getDoi());
		dto.setPublicationDate(paper.getPublicationDate());
		dto.setPublicationYear(paper.getPublicationYear());
		dto.setCitationCount(paper.getCitationCount());
		dto.setPdfUrl(paper.getPdfUrl());
		dto.setStatus(paper.getStatus());
		if (paper.getPaperAuthors() != null) {
			dto.setAuthors(paper.getPaperAuthors().stream()
					.sorted(Comparator.comparingInt(PaperAuthor::getAuthorOrder))
					.map(pa -> pa.getAuthor().getFirstname() + " " + pa.getAuthor().getLastname())
					.collect(Collectors.toList()));
			dto.setAffiliations(paper.getPaperAuthors().stream()
					.map(pa -> {
						if (pa.getAuthor().getAffiliation() == null)
							return null;
						return pa.getAuthor().getAffiliation().getName();
					})
					.filter(Objects::nonNull)
					.distinct()
					.collect(Collectors.toList()));
		}
		if (paper.getKeywords() != null) {
			dto.setKeywords(paper.getKeywords().stream().map(Keyword::getName).collect(Collectors.toList()));
		}
		if (paper.getVolume() != null && paper.getVolume().getJournal() != null) {
			dto.setJournalName(paper.getVolume().getJournal().getTitle());
			dto.setJournalImpactFactor(paper.getVolume().getJournal().getImpactFactor());
		}
		if (paper.getConference() != null) {
			dto.setConferenceName(paper.getConference().getName());
		}
		if (paper.getPaperFields() != null) {
			dto.setResearchFields(paper.getPaperFields().stream()
					.map(pf -> pf.getResearchField().getFieldname())
					.distinct()
					.collect(Collectors.toList()));
		}
		return dto;
	}

	public List<PaperListItemDTO> findRelatedPapers(Long paperId, int limit) {
		Paper paper = paperRepository.findByIdWithRelations(paperId)
				.orElseThrow(() -> new NoSuchElementException("Paper not found: " + paperId));

		Set<Long> keywordIds = paper.getKeywords().stream()
				.map(Keyword::getKeywordId)
				.collect(Collectors.toSet());

		if (keywordIds.isEmpty()) {
			return Collections.emptyList();
		}

		Specification<Paper> spec = (root, query, cb) -> {
			query.distinct(true);
			Join<Paper, Keyword> keywordJoin = root.join("keywords", JoinType.INNER);
			Predicate hasCommonKeyword = keywordJoin.get("keywordId").in(keywordIds);
			Predicate notSelf = cb.notEqual(root.get("paperId"), paperId);
			return cb.and(hasCommonKeyword, notSelf);
		};

		Pageable pageable = PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "citationCount"));
		Page<Paper> page = paperRepository.findAll(spec, pageable);
		return page.getContent().stream()
				.map(this::toListItemDto)
				.collect(Collectors.toList());
	}

	private PaperQualitySnapshotDTO toQualitySnapshotDto(PaperQualitySnapshot snapshot) {
		PaperQualitySnapshotDTO dto = new PaperQualitySnapshotDTO();
		dto.setId(snapshot.getId());
		dto.setAiVersion(snapshot.getAiVersion());
		dto.setOverallScore(snapshot.getOverallScore());
		dto.setSummary(snapshot.getSummary());
		dto.setRawPayload(snapshot.getRawPayload());
		dto.setCreatedAt(snapshot.getCreatedAt());
		return dto;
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
}

