package com.examly.springapp.dto;

import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplateDTO {
    private Long id;
    private Long creatorId;
    private String name;
    private String description;
    private String templateData;
    private String category;
    private Boolean isPublic;
    private Date createdDate;
    private Integer usageCount;
}
