package com.examly.springapp.service;

import com.examly.springapp.dto.WhiteboardDTO;
import com.examly.springapp.model.Whiteboard;
import com.examly.springapp.model.Workspace;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.WhiteboardRepository;
import com.examly.springapp.repository.WorkspaceRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.exception.WorkspaceNotFoundException;
import com.examly.springapp.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WhiteboardService {

    private final WhiteboardRepository whiteboardRepository;
    private final WorkspaceRepository workspaceRepository;
    private final UserRepository userRepository;

    public WhiteboardService(WhiteboardRepository whiteboardRepository,
                             WorkspaceRepository workspaceRepository,
                             UserRepository userRepository) {
        this.whiteboardRepository = whiteboardRepository;
        this.workspaceRepository = workspaceRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public WhiteboardDTO createWhiteboard(Long workspaceId, WhiteboardDTO dto) {
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new WorkspaceNotFoundException("Workspace not found with id: " + workspaceId));
        User creator = userRepository.findById(dto.getCreatedById())
                .orElseThrow(() -> new UserNotFoundException("Creator user not found with id: " + dto.getCreatedById()));

        Whiteboard whiteboard = new Whiteboard();
        whiteboard.setWorkspace(workspace);
        whiteboard.setName(dto.getName());
        whiteboard.setCanvasData(dto.getCanvasData());
        whiteboard.setVersion(dto.getVersion() != null ? dto.getVersion() : 1);
        whiteboard.setCreatedBy(creator);

        Whiteboard saved = whiteboardRepository.save(whiteboard);
        return convertToDTO(saved);
    }

    public List<WhiteboardDTO> getWhiteboardsByWorkspace(Long workspaceId) {
        return whiteboardRepository.findByWorkspaceId(workspaceId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public WhiteboardDTO getWhiteboardById(Long id) {
        Whiteboard whiteboard = whiteboardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Whiteboard not found with id: " + id));
        return convertToDTO(whiteboard);
    }

    @Transactional
    public WhiteboardDTO updateWhiteboard(Long id, WhiteboardDTO dto) {
        Whiteboard whiteboard = whiteboardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Whiteboard not found with id: " + id));
        whiteboard.setName(dto.getName());
        whiteboard.setCanvasData(dto.getCanvasData());
        if (dto.getVersion() != null) {
            whiteboard.setVersion(dto.getVersion());
        }
        Whiteboard saved = whiteboardRepository.save(whiteboard);
        return convertToDTO(saved);
    }

    @Transactional
    public void deleteWhiteboard(Long id) {
        Whiteboard whiteboard = whiteboardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Whiteboard not found with id: " + id));
        whiteboardRepository.delete(whiteboard);
    }

    public WhiteboardDTO convertToDTO(Whiteboard whiteboard) {
        return new WhiteboardDTO(
                whiteboard.getId(),
                whiteboard.getWorkspace().getId(),
                whiteboard.getName(),
                whiteboard.getCanvasData(),
                whiteboard.getVersion(),
                whiteboard.getCreatedDate(),
                whiteboard.getLastModified(),
                whiteboard.getCreatedBy().getId()
        );
    }
}
