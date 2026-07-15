package com.examly.springapp.repository;

import com.examly.springapp.model.CollaborationSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CollaborationSessionRepository extends JpaRepository<CollaborationSession, Long> {
    List<CollaborationSession> findByWorkspaceId(Long workspaceId);
    List<CollaborationSession> findByWorkspaceIdAndSessionEndIsNull(Long workspaceId);
    Optional<CollaborationSession> findByWorkspaceIdAndUserIdAndSessionEndIsNull(Long workspaceId, Long userId);
}
