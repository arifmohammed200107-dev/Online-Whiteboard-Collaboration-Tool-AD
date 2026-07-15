package com.examly.springapp.repository;

import com.examly.springapp.model.VersionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VersionHistoryRepository extends JpaRepository<VersionHistory, Long> {
    List<VersionHistory> findByWhiteboardIdOrderByVersionNumberDesc(Long whiteboardId);
}
