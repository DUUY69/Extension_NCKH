package com.paperapi.paper_api.dto;

import lombok.Data;

import java.util.List;

@Data
public class PaperSummaryDTO {
	private String doi;
	private String title;
	private String abstractText;
	private String publicationDate;
	private Integer publicationYear;
	private Long citationCount;
	private String pdfUrl;
	private List<String> keywords;
	private List<String> authors;
	private String journalName;
	private String conferenceName;
}

