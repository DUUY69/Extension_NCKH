package com.paperapi.paper_api.repository;

import com.paperapi.paper_api.entity.PaperReviewFeedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaperReviewFeedbackRepository extends JpaRepository<PaperReviewFeedback, Long> {
	List<PaperReviewFeedback> findTop20ByPaper_PaperIdOrderByCreatedAtDesc(Long paperId);
}

