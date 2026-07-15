package com.examly.springapp.service;

import com.examly.springapp.dto.AnalyticsDTO;
import com.examly.springapp.repository.WorkspaceRepository;
import com.examly.springapp.repository.WhiteboardRepository;
import com.examly.springapp.repository.DrawingElementRepository;
import com.examly.springapp.repository.CommentRepository;
import com.examly.springapp.repository.WorkspaceMemberRepository;
import com.examly.springapp.repository.CollaborationSessionRepository;
import com.examly.springapp.exception.WorkspaceNotFoundException;
import com.examly.springapp.model.Whiteboard;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyticsService {

    private final WorkspaceRepository workspaceRepository;
    private final WhiteboardRepository whiteboardRepository;
    private final DrawingElementRepository drawingElementRepository;
    private final CommentRepository commentRepository;
    private final WorkspaceMemberRepository workspaceMemberRepository;
    private final CollaborationSessionRepository collaborationSessionRepository;

    public AnalyticsService(WorkspaceRepository workspaceRepository,
                            WhiteboardRepository whiteboardRepository,
                            DrawingElementRepository drawingElementRepository,
                            CommentRepository commentRepository,
                            WorkspaceMemberRepository workspaceMemberRepository,
                            CollaborationSessionRepository collaborationSessionRepository) {
        this.workspaceRepository = workspaceRepository;
        this.whiteboardRepository = whiteboardRepository;
        this.drawingElementRepository = drawingElementRepository;
        this.commentRepository = commentRepository;
        this.workspaceMemberRepository = workspaceMemberRepository;
        this.collaborationSessionRepository = collaborationSessionRepository;
    }

    public AnalyticsDTO getWorkspaceAnalytics(Long workspaceId) {
        if (!workspaceRepository.existsById(workspaceId)) {
            throw new WorkspaceNotFoundException("Workspace not found with id: " + workspaceId);
        }

        long activeUsersCount = workspaceMemberRepository.findByWorkspaceId(workspaceId).stream()
                .filter(m -> "ACCEPTED".equals(m.getStatus()))
                .count();

        List<Whiteboard> whiteboards = whiteboardRepository.findByWorkspaceId(workspaceId);
        long totalWhiteboardsCount = whiteboards.size();

        long totalDrawingsCount = 0;
        long totalCommentsCount = 0;
        for (Whiteboard wb : whiteboards) {
            totalDrawingsCount += drawingElementRepository.findByWhiteboardId(wb.getId()).size();
            totalCommentsCount += commentRepository.findByWhiteboardId(wb.getId()).size();
        }

        long totalSessionsCount = collaborationSessionRepository.findByWorkspaceId(workspaceId).size();
        long totalActionsCount = collaborationSessionRepository.findByWorkspaceId(workspaceId).stream()
                .mapToLong(s -> s.getActionCount() != null ? s.getActionCount() : 0)
                .sum();

        return new AnalyticsDTO(
                workspaceId,
                activeUsersCount,
                totalWhiteboardsCount,
                totalDrawingsCount,
                totalCommentsCount,
                totalSessionsCount,
                totalActionsCount
        );
    }
}
