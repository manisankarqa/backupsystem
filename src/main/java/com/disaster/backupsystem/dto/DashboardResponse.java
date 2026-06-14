package com.disaster.backupsystem.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DashboardResponse {

    private Long totalBackups;

    private Long totalRestores;

    private Long successfulBackups;

    private Long failedBackups;
    
    private String lastBackupStatus;

    private String systemStatus;

    private String backupStorageUsage;
}