package com.paperapi.paper_api.dto;

import com.paperapi.paper_api.entity.PaperStatus;
import lombok.Data;

import java.util.List;

@Data
public class UpdatePaperRequest {
	private String title;
	private String abstractText;
	private String pdfUrl;
	private String publicationDate;
	private Integer publicationYear;
	private Long citationCount;
	private PaperStatus status;
	private List<String> keywords;
	private String reviewer;
	private String note;
}

