package com.examly.springapp.service;

import com.examly.springapp.dto.TemplateDTO;
import com.examly.springapp.dto.WhiteboardDTO;
import com.examly.springapp.model.Template;
import com.examly.springapp.model.Whiteboard;
import com.examly.springapp.model.Workspace;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.TemplateRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.repository.WorkspaceRepository;
import com.examly.springapp.repository.WhiteboardRepository;
import com.examly.springapp.exception.UserNotFoundException;
import com.examly.springapp.exception.WorkspaceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TemplateService {

    private final TemplateRepository templateRepository;
    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;
    private final WhiteboardRepository whiteboardRepository;

    public TemplateService(TemplateRepository templateRepository,
                           UserRepository userRepository,
                           WorkspaceRepository workspaceRepository,
                           WhiteboardRepository whiteboardRepository) {
        this.templateRepository = templateRepository;
        this.userRepository = userRepository;
        this.workspaceRepository = workspaceRepository;
        this.whiteboardRepository = whiteboardRepository;
    }

    @Transactional
    public TemplateDTO createTemplate(TemplateDTO dto) {
        User creator = userRepository.findById(dto.getCreatorId())
                .orElseThrow(() -> new UserNotFoundException("Creator user not found with id: " + dto.getCreatorId()));

        Template template = new Template();
        template.setCreator(creator);
        template.setName(dto.getName());
        template.setDescription(dto.getDescription());
        template.setTemplateData(dto.getTemplateData());
        template.setCategory(dto.getCategory());
        template.setIsPublic(dto.getIsPublic() != null ? dto.getIsPublic() : true);
        template.setUsageCount(0);

        Template saved = templateRepository.save(template);
        return convertToDTO(saved);
    }

    public List<TemplateDTO> getAvailableTemplates(Long userId) {
        return templateRepository.findByIsPublicTrueOrCreatorId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TemplateDTO> getAllPublicTemplates() {
        return templateRepository.findByIsPublicTrue().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TemplateDTO getTemplateById(Long id) {
        Template template = templateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found with id: " + id));
        return convertToDTO(template);
    }

    @Transactional
    public TemplateDTO updateTemplate(Long id, TemplateDTO dto) {
        Template template = templateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found with id: " + id));
        template.setName(dto.getName());
        template.setDescription(dto.getDescription());
        template.setTemplateData(dto.getTemplateData());
        template.setCategory(dto.getCategory());
        if (dto.getIsPublic() != null) {
            template.setIsPublic(dto.getIsPublic());
        }
        Template saved = templateRepository.save(template);
        return convertToDTO(saved);
    }

    @Transactional
    public void deleteTemplate(Long id) {
        Template template = templateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found with id: " + id));
        templateRepository.delete(template);
    }

    @Transactional
    public WhiteboardDTO createWhiteboardFromTemplate(Long templateId, Long workspaceId, Long userId) {
        Template template = templateRepository.findById(templateId)
                .orElseThrow(() -> new RuntimeException("Template not found with id: " + templateId));
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new WorkspaceNotFoundException("Workspace not found with id: " + workspaceId));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

        Whiteboard whiteboard = new Whiteboard();
        whiteboard.setWorkspace(workspace);
        whiteboard.setName(template.getName() + " (From Template)");
        whiteboard.setCanvasData(template.getTemplateData());
        whiteboard.setVersion(1);
        whiteboard.setCreatedBy(user);

        template.setUsageCount(template.getUsageCount() + 1);
        templateRepository.save(template);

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

    public TemplateDTO convertToDTO(Template template) {
        return new TemplateDTO(
                template.getId(),
                template.getCreator().getId(),
                template.getName(),
                template.getDescription(),
                template.getTemplateData(),
                template.getCategory(),
                template.getIsPublic(),
                template.getCreatedDate(),
                template.getUsageCount()
        );
    }
}
