package com.paperapi.paper_api.dto;

import com.paperapi.paper_api.entity.PaperStatus;
import lombok.Data;

import java.util.List;

@Data
public class PaperDetailDTO {
	private Long paperId;
	private String title;
	private String abstractText;
	private String doi;
	private String publicationDate;
	private Integer publicationYear;
	private Long citationCount;
	private String pdfUrl;
	private PaperStatus status;
	private List<String> authors;
	private List<String> affiliations;
	private List<String> keywords;
	private String journalName;
	private Double journalImpactFactor;
	private String conferenceName;
	private List<String> researchFields;
	private FilteredPaperDTO filteredAnalysis;
	private List<PaperQualitySnapshotDTO> snapshots;
	private List<PaperReviewFeedbackDTO> reviewFeedback;
}

