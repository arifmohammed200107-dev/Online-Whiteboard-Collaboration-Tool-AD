package com.examly.springapp.dto;

import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DrawingDTO {
    private Long id;
    private Long whiteboardId;
    private String elementType;
    private String elementData;
    private String position;
    private String properties;
    private Long createdById;
    private Date createdDate;
    private Date lastModified;
}
