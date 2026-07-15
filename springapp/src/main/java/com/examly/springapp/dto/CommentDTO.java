package com.examly.springapp.dto;

import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTO {
    private Long id;
    private Long whiteboardId;
    private Long userId;
    private String content;
    private String position;
    private String elementId;
    private Date createdDate;
    private Boolean isResolved;
}
