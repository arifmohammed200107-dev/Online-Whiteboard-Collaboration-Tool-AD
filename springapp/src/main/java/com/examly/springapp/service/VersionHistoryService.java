package com.examly.springapp.service;

import com.examly.springapp.dto.VersionHistoryDTO;
import com.examly.springapp.dto.WhiteboardDTO;
import com.examly.springapp.model.VersionHistory;
import com.examly.springapp.model.Whiteboard;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.VersionHistoryRepository;
import com.examly.springapp.repository.WhiteboardRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VersionHistoryService {

    private final VersionHistoryRepository versionHistoryRepository;
    private final WhiteboardRepository whiteboardRepository;
    private final UserRepository userRepository;

    public VersionHistoryService(VersionHistoryRepository versionHistoryRepository,
                                 WhiteboardRepository whiteboardRepository,
                                 UserRepository userRepository) {
        this.versionHistoryRepository = versionHistoryRepository;
        this.whiteboardRepository = whiteboardRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public VersionHistoryDTO createVersionCheckpoint(Long whiteboardId, VersionHistoryDTO dto) {
        Whiteboard whiteboard = whiteboardRepository.findById(whiteboardId)
                .orElseThrow(() -> new RuntimeException("Whiteboard not found with id: " + whiteboardId));
        User user = userRepository.findById(dto.getChangeById())
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + dto.getChangeById()));

        int nextVersion = whiteboard.getVersion() + 1;
        whiteboard.setVersion(nextVersion);
        whiteboardRepository.save(whiteboard);

        VersionHistory history = new VersionHistory();
        history.setWhiteboard(whiteboard);
        history.setVersionNumber(nextVersion);
        history.setChangeData(whiteboard.getCanvasData());
        history.setChangeBy(user);
        history.setChangeDescription(dto.getChangeDescription());

        VersionHistory saved = versionHistoryRepository.save(history);
        return convertToDTO(saved);
    }

    public List<VersionHistoryDTO> getVersionHistory(Long whiteboardId) {
        return versionHistoryRepository.findByWhiteboardIdOrderByVersionNumberDesc(whiteboardId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public WhiteboardDTO rollbackToVersion(Long whiteboardId, Integer versionNumber) {
        Whiteboard whiteboard = whiteboardRepository.findById(whiteboardId)
                .orElseThrow(() -> new RuntimeException("Whiteboard not found with id: " + whiteboardId));

        List<VersionHistory> histories = versionHistoryRepository.findByWhiteboardIdOrderByVersionNumberDesc(whiteboardId);
        VersionHistory targetVersion = histories.stream()
                .filter(vh -> vh.getVersionNumber().equals(versionNumber))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Version " + versionNumber + " not found for whiteboard " + whiteboardId));

        whiteboard.setCanvasData(targetVersion.getChangeData());
        whiteboard.setVersion(whiteboard.getVersion() + 1);
        Whiteboard saved = whiteboardRepository.save(whiteboard);

        return new WhiteboardDTO(
                saved.getId(),
                saved.getWorkspace().getId(),
                saved.getName(),
                saved.getCanvasData(),
                saved.getVersion(),
                saved.getCreatedDate(),
                saved.getLastModified(),
                saved.getCreatedBy().getId()
        );
    }

    public VersionHistoryDTO convertToDTO(VersionHistory history) {
        return new VersionHistoryDTO(
                history.getId(),
                history.getWhiteboard().getId(),
                history.getVersionNumber(),
                history.getChangeData(),
                history.getChangeBy().getId(),
                history.getChangeDate(),
                history.getChangeDescription()
        );
    }
}
