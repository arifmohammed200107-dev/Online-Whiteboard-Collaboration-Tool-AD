package com.examly.springapp.controller;

import com.examly.springapp.dto.InvitationDTO;
import com.examly.springapp.dto.UserDTO;
import com.examly.springapp.service.InvitationService;
import com.examly.springapp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/invitations")
@SecurityRequirement(name = "Bearer Authentication")
public class InvitationController {

    private final InvitationService invitationService;
    private final UserService userService;

    public InvitationController(InvitationService invitationService, UserService userService) {
        this.invitationService = invitationService;
        this.userService = userService;
    }

    @GetMapping("/workspace/{workspaceId}")
    public ResponseEntity<List<InvitationDTO>> getWorkspaceInvitations(@PathVariable("workspaceId") Long workspaceId) {
        List<InvitationDTO> invitations = invitationService.getInvitationsByWorkspace(workspaceId);
        return ResponseEntity.ok(invitations);
    }

    @GetMapping("/email")
    public ResponseEntity<List<InvitationDTO>> getInvitationsByEmail(@RequestParam("email") String email) {
        List<InvitationDTO> invitations = invitationService.getInvitationsByEmail(email);
        return ResponseEntity.ok(invitations);
    }

    @PostMapping("/accept")
    public ResponseEntity<InvitationDTO> acceptInvitation(@RequestParam("token") String token) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDTO user = userService.getUserByUsername(username);
        InvitationDTO invitation = invitationService.acceptInvitation(token, user.getId());
        return ResponseEntity.ok(invitation);
    }

    @PostMapping("/reject")
    public ResponseEntity<InvitationDTO> rejectInvitation(@RequestParam("token") String token) {
        InvitationDTO invitation = invitationService.rejectInvitation(token);
        return ResponseEntity.ok(invitation);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvitation(@PathVariable("id") Long id) {
        invitationService.deleteInvitation(id);
        return ResponseEntity.ok().build();
    }
}
