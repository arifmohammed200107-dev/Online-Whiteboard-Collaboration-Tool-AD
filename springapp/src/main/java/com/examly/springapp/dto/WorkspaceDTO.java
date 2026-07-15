package com.examly.springapp.dto;

import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkspaceDTO {
    private Long id;
    private Long ownerId;
    private String name;
    private String description;
    private String settings;
    private String privacyLevel;
    private Date createdDate;
    private Date lastModified;
    private Boolean isActive;
}
