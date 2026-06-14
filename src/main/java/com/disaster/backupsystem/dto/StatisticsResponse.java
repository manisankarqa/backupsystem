package com.disaster.backupsystem.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StatisticsResponse {

    private long totalBackups;

    private long totalRestores;

    private long successfulBackups;

    private long failedBackups;

    private long activeAlerts;
}