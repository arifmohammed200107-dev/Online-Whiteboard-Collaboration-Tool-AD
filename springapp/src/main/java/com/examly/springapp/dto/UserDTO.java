package com.examly.springapp.dto;

import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private String role;
    private String profilePicture;
    private Long organizationId;
    private String preferences;
    private Date createdDate;
    private Date lastLogin;
    private Boolean isActive;
}
