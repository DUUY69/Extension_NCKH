package com.paperapi.paper_api.dto;

import com.paperapi.paper_api.entity.PaperStatus;
import lombok.Data;

@Data
public class AdminPaperDTO {
	private Long paperId;
	private String title;
	private String doi;
	private String publicationDate;
	private Long citationCount;
	private PaperStatus status;
	private String journalName;
	private String conferenceName;
}

