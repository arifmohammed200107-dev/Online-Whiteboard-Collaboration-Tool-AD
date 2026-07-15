package com.examly.springapp.service;

import com.examly.springapp.dto.WorkspaceDTO;
import com.examly.springapp.model.Workspace;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.WorkspaceRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.exception.WorkspaceNotFoundException;
import com.examly.springapp.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkspaceService {

    private final WorkspaceRepository workspaceRepository;
    private final UserRepository userRepository;

    public WorkspaceService(WorkspaceRepository workspaceRepository, UserRepository userRepository) {
        this.workspaceRepository = workspaceRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public WorkspaceDTO createWorkspace(WorkspaceDTO dto) {
        User owner = userRepository.findById(dto.getOwnerId())
                .orElseThrow(() -> new UserNotFoundException("Owner user not found with id: " + dto.getOwnerId()));
        
        Workspace workspace = new Workspace();
        workspace.setName(dto.getName());
        workspace.setDescription(dto.getDescription());
        workspace.setOwner(owner);
        workspace.setSettings(dto.getSettings());
        workspace.setPrivacyLevel(dto.getPrivacyLevel() != null ? dto.getPrivacyLevel() : "PRIVATE");
        workspace.setIsActive(true);

        Workspace saved = workspaceRepository.save(workspace);
        return convertToDTO(saved);
    }

    public List<WorkspaceDTO> getWorkspacesByOwner(Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + ownerId));
        return workspaceRepository.findByOwner(owner).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<WorkspaceDTO> getActiveWorkspacesByOwnerId(Long ownerId) {
        return workspaceRepository.findByOwnerIdAndIsActiveTrue(ownerId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public WorkspaceDTO getWorkspaceById(Long id) {
        Workspace workspace = workspaceRepository.findById(id)
                .orElseThrow(() -> new WorkspaceNotFoundException("Workspace not found with id: " + id));
        return convertToDTO(workspace);
    }

    @Transactional
    public WorkspaceDTO updateWorkspace(Long id, WorkspaceDTO dto) {
        Workspace workspace = workspaceRepository.findById(id)
                .orElseThrow(() -> new WorkspaceNotFoundException("Workspace not found with id: " + id));
        workspace.setName(dto.getName());
        workspace.setDescription(dto.getDescription());
        workspace.setSettings(dto.getSettings());
        workspace.setPrivacyLevel(dto.getPrivacyLevel());
        if (dto.getIsActive() != null) {
            workspace.setIsActive(dto.getIsActive());
        }
        Workspace saved = workspaceRepository.save(workspace);
        return convertToDTO(saved);
    }

    @Transactional
    public void deleteWorkspace(Long id) {
        Workspace workspace = workspaceRepository.findById(id)
                .orElseThrow(() -> new WorkspaceNotFoundException("Workspace not found with id: " + id));
        workspace.setIsActive(false);
        workspaceRepository.save(workspace);
    }

    public WorkspaceDTO convertToDTO(Workspace workspace) {
        return new WorkspaceDTO(
                workspace.getId(),
                workspace.getOwner().getId(),
                workspace.getName(),
                workspace.getDescription(),
                workspace.getSettings(),
                workspace.getPrivacyLevel(),
                workspace.getCreatedDate(),
                workspace.getLastModified(),
                workspace.getIsActive()
        );
    }
}
