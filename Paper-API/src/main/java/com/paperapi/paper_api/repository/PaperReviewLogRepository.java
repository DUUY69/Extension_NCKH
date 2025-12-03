package com.paperapi.paper_api.repository;

import com.paperapi.paper_api.entity.PaperReviewLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaperReviewLogRepository extends JpaRepository<PaperReviewLog, Long> {
}

