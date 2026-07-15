package com.examly.springapp.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsDTO {
    private Long workspaceId;
    private Long activeUsersCount;
    private Long totalWhiteboardsCount;
    private Long totalDrawingsCount;
    private Long totalCommentsCount;
    private Long totalSessionsCount;
    private Long totalActionsCount;
}
