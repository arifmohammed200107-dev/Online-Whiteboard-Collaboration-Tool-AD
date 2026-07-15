package com.examly.springapp.dto;

import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WhiteboardDTO {
    private Long id;
    private Long workspaceId;
    private String name;
    private String canvasData;
    private Integer version;
    private Date createdDate;
    private Date lastModified;
    private Long createdById;
}
