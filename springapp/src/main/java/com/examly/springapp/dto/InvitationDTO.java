package com.examly.springapp.dto;

import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvitationDTO {
    private Long id;
    private Long workspaceId;
    private String email;
    private String role;
    private Long invitedById;
    private Date invitedDate;
    private String status;
    private Date expiryDate;
    private String token;
}
