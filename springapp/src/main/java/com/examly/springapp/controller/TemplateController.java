package com.examly.springapp.controller;

import com.examly.springapp.dto.TemplateDTO;
import com.examly.springapp.dto.WhiteboardDTO;
import com.examly.springapp.dto.UserDTO;
import com.examly.springapp.service.TemplateService;
import com.examly.springapp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/templates")
@SecurityRequirement(name = "Bearer Authentication")
public class TemplateController {

    private final TemplateService templateService;
    private final UserService userService;

    public TemplateController(TemplateService templateService, UserService userService) {
        this.templateService = templateService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<TemplateDTO>> getAvailableTemplates() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDTO user = userService.getUserByUsername(username);
        List<TemplateDTO> templates = templateService.getAvailableTemplates(user.getId());
        return ResponseEntity.ok(templates);
    }

    @PostMapping
    public ResponseEntity<TemplateDTO> createTemplate(@RequestBody TemplateDTO dto) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDTO user = userService.getUserByUsername(username);
        dto.setCreatorId(user.getId());
        TemplateDTO created = templateService.createTemplate(dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TemplateDTO> getTemplateDetails(@PathVariable("id") Long id) {
        TemplateDTO template = templateService.getTemplateById(id);
        return ResponseEntity.ok(template);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TemplateDTO> updateTemplate(@PathVariable("id") Long id, @RequestBody TemplateDTO dto) {
        TemplateDTO updated = templateService.updateTemplate(id, dto);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/{id}/use")
    public ResponseEntity<WhiteboardDTO> createWhiteboardFromTemplate(
            @PathVariable("id") Long id,
            @RequestParam("workspaceId") Long workspaceId) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDTO user = userService.getUserByUsername(username);
        WhiteboardDTO whiteboard = templateService.createWhiteboardFromTemplate(id, workspaceId, user.getId());
        return ResponseEntity.ok(whiteboard);
    }
}
