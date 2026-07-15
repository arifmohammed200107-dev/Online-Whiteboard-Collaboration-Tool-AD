package com.examly.springapp.service;

import com.examly.springapp.dto.InvitationDTO;
import com.examly.springapp.model.Invitation;
import com.examly.springapp.model.Workspace;
import com.examly.springapp.model.WorkspaceMember;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.InvitationRepository;
import com.examly.springapp.repository.WorkspaceRepository;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.repository.WorkspaceMemberRepository;
import com.examly.springapp.exception.WorkspaceNotFoundException;
import com.examly.springapp.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class InvitationService {

    private final InvitationRepository invitationRepository;
    private final WorkspaceRepository workspaceRepository;
    private final UserRepository userRepository;
    private final WorkspaceMemberRepository workspaceMemberRepository;

    public InvitationService(InvitationRepository invitationRepository,
                             WorkspaceRepository workspaceRepository,
                             UserRepository userRepository,
                             WorkspaceMemberRepository workspaceMemberRepository) {
        this.invitationRepository = invitationRepository;
        this.workspaceRepository = workspaceRepository;
        this.userRepository = userRepository;
        this.workspaceMemberRepository = workspaceMemberRepository;
    }

    @Transactional
    public InvitationDTO inviteUser(Long workspaceId, InvitationDTO dto) {
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new WorkspaceNotFoundException("Workspace not found with id: " + workspaceId));
        User inviter = userRepository.findById(dto.getInvitedById())
                .orElseThrow(() -> new UserNotFoundException("Inviter user not found with id: " + dto.getInvitedById()));

        Invitation invitation = new Invitation();
        invitation.setWorkspace(workspace);
        invitation.setEmail(dto.getEmail());
        invitation.setRole(dto.getRole() != null ? dto.getRole() : "COLLABORATOR");
        invitation.setInvitedBy(inviter);
        invitation.setStatus("PENDING");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        invitation.setExpiryDate(cal.getTime());
        invitation.setToken(UUID.randomUUID().toString());

        Invitation saved = invitationRepository.save(invitation);
        return convertToDTO(saved);
    }

    public List<InvitationDTO> getInvitationsByWorkspace(Long workspaceId) {
        return invitationRepository.findByWorkspaceId(workspaceId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<InvitationDTO> getInvitationsByEmail(String email) {
        return invitationRepository.findByEmail(email).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public InvitationDTO acceptInvitation(String token, Long userId) {
        Invitation invitation = invitationRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invitation not found with token: " + token));

        if ("ACCEPTED".equals(invitation.getStatus())) {
            throw new IllegalStateException("Invitation already accepted");
        }
        if (invitation.getExpiryDate() != null && invitation.getExpiryDate().before(new Date())) {
            invitation.setStatus("EXPIRED");
            invitationRepository.save(invitation);
            throw new IllegalStateException("Invitation has expired");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

        WorkspaceMember member = new WorkspaceMember();
        member.setWorkspace(invitation.getWorkspace());
        member.setUser(user);
        member.setRole(invitation.getRole());
        member.setInvitedDate(invitation.getInvitedDate());
        member.setJoinedDate(new Date());
        member.setStatus("ACCEPTED");
        workspaceMemberRepository.save(member);

        invitation.setStatus("ACCEPTED");
        Invitation saved = invitationRepository.save(invitation);
        return convertToDTO(saved);
    }

    @Transactional
    public InvitationDTO rejectInvitation(String token) {
        Invitation invitation = invitationRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invitation not found with token: " + token));

        invitation.setStatus("DECLINED");
        Invitation saved = invitationRepository.save(invitation);
        return convertToDTO(saved);
    }

    @Transactional
    public void deleteInvitation(Long id) {
        Invitation invitation = invitationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invitation not found with id: " + id));
        invitationRepository.delete(invitation);
    }

    public InvitationDTO convertToDTO(Invitation invitation) {
        return new InvitationDTO(
                invitation.getId(),
                invitation.getWorkspace().getId(),
                invitation.getEmail(),
                invitation.getRole(),
                invitation.getInvitedBy().getId(),
                invitation.getInvitedDate(),
                invitation.getStatus(),
                invitation.getExpiryDate(),
                invitation.getToken()
        );
    }
}
