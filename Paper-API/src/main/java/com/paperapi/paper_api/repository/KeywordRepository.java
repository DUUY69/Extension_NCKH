package com.paperapi.paper_api.repository;

import com.paperapi.paper_api.entity.Keyword;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface KeywordRepository extends JpaRepository<Keyword, Long> {
	Optional<Keyword> findByNameIgnoreCase(String name);
}

