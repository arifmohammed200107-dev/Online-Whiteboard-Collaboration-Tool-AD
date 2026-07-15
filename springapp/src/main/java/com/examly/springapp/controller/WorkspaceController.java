package com.examly.springapp.controller;

import com.examly.springapp.dto.WorkspaceDTO;
import com.examly.springapp.dto.InvitationDTO;
import com.examly.springapp.dto.UserDTO;
import com.examly.springapp.service.WorkspaceService;
import com.examly.springapp.service.InvitationService;
import com.examly.springapp.service.UserService;
import com.examly.springapp.service.WebSocketService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/workspaces")
@SecurityRequirement(name = "Bearer Authentication")
public class WorkspaceController {

    private final WorkspaceService workspaceService;
    private final InvitationService invitationService;
    private final UserService userService;
    private final WebSocketService webSocketService;

    public WorkspaceController(WorkspaceService workspaceService,
                               InvitationService invitationService,
                               UserService userService,
                               WebSocketService webSocketService) {
        this.workspaceService = workspaceService;
        this.invitationService = invitationService;
        this.userService = userService;
        this.webSocketService = webSocketService;
    }

    @PostMapping
    public ResponseEntity<WorkspaceDTO> createWorkspace(@RequestBody WorkspaceDTO dto) {
        WorkspaceDTO created = workspaceService.createWorkspace(dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<WorkspaceDTO>> listUserWorkspaces() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDTO user = userService.getUserByUsername(username);
        List<WorkspaceDTO> workspaces = workspaceService.getActiveWorkspacesByOwnerId(user.getId());
        return ResponseEntity.ok(workspaces);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkspaceDTO> getWorkspaceDetails(@PathVariable("id") Long id) {
        WorkspaceDTO workspace = workspaceService.getWorkspaceById(id);
        return ResponseEntity.ok(workspace);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkspaceDTO> updateWorkspaceSettings(@PathVariable("id") Long id, @RequestBody WorkspaceDTO dto) {
        WorkspaceDTO updated = workspaceService.updateWorkspace(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkspace(@PathVariable("id") Long id) {
        workspaceService.deleteWorkspace(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/invite")
    public ResponseEntity<InvitationDTO> inviteUser(@PathVariable("id") Long id, @RequestBody InvitationDTO dto) {
        InvitationDTO invitation = invitationService.inviteUser(id, dto);
        return ResponseEntity.ok(invitation);
    }

    @GetMapping("/{id}/presence")
    public ResponseEntity<Set<String>> getActiveUsers(@PathVariable("id") Long id) {
        Set<String> activeUsers = webSocketService.getActiveUsers(id);
        return ResponseEntity.ok(activeUsers);
    }
}
