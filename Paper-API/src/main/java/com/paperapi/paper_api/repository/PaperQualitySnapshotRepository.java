package com.paperapi.paper_api.repository;

import com.paperapi.paper_api.entity.PaperQualitySnapshot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaperQualitySnapshotRepository extends JpaRepository<PaperQualitySnapshot, Long> {
	List<PaperQualitySnapshot> findTop5ByPaper_PaperIdOrderByCreatedAtDesc(Long paperId);
}

