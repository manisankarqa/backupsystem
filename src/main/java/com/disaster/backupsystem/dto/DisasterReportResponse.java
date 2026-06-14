package com.disaster.backupsystem.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DisasterReportResponse {

    private long totalBackups;

    private long totalRestores;

    private long alerts;

    private String status;
}