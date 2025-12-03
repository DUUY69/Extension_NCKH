package com.paperapi.paper_api.repository;

import com.paperapi.paper_api.entity.CrawlHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CrawlHistoryRepository extends JpaRepository<CrawlHistory, Long> {
}

