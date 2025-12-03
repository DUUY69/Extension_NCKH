package com.paperapi.paper_api.dto;

import com.paperapi.paper_api.entity.PaperStatus;
import lombok.Data;

import java.util.List;

@Data
public class PaperListItemDTO {
	private Long paperId;
	private String title;
	private String doi;
	private String publicationDate;
	private Integer publicationYear;
	private Long citationCount;
	private PaperStatus status;
	private String journalName;
	private String conferenceName;
	private List<String> authors;
	private List<String> keywords;
}

