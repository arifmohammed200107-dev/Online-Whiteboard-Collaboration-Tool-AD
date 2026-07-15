package com.examly.springapp.dto;

import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VersionHistoryDTO {
    private Long id;
    private Long whiteboardId;
    private Integer versionNumber;
    private String changeData;
    private Long changeById;
    private Date changeDate;
    private String changeDescription;
}
