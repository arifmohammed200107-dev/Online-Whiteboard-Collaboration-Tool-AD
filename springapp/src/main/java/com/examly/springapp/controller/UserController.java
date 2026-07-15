package com.examly.springapp.controller;

import com.examly.springapp.dto.UserDTO;
import com.examly.springapp.service.UserService;
import com.examly.springapp.service.WorkspaceService;
import com.examly.springapp.dto.WorkspaceDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/users")
@SecurityRequirement(name = "Bearer Authentication")
public class UserController {

    private final UserService userService;
    private final WorkspaceService workspaceService;

    public UserController(UserService userService, WorkspaceService workspaceService) {
        this.userService = userService;
        this.workspaceService = workspaceService;
    }

    @GetMapping("/profile")
    public ResponseEntity<UserDTO> getUserProfile() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDTO profile = userService.getUserByUsername(username);
        return ResponseEntity.ok(profile);
    }

    @PutMapping("/profile")
    public ResponseEntity<UserDTO> updateUserProfile(@RequestBody UserDTO dto) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDTO updated = userService.updateUserProfile(username, dto);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}/workspaces")
    public ResponseEntity<List<WorkspaceDTO>> getUserWorkspaces(@PathVariable("id") Long id) {
        List<WorkspaceDTO> workspaces = workspaceService.getActiveWorkspacesByOwnerId(id);
        return ResponseEntity.ok(workspaces);
    }
}
