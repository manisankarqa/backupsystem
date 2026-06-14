package com.disaster.backupsystem.service;

import com.disaster.backupsystem.entity.BackupMetadata;
import java.util.List;
import com.disaster.backupsystem.entity.RestoreLog;
import com.disaster.backupsystem.dto.DashboardResponse;
import com.disaster.backupsystem.dto.DisasterReportResponse;
import com.disaster.backupsystem.dto.StatisticsResponse;
import com.disaster.backupsystem.dto.VerificationResponse;

public interface BackupService {

    BackupMetadata startBackup(String type);

    BackupMetadata getBackupStatus(Long id);

    RestoreLog restoreBackup(Long backupId);

    RestoreLog getRestoreStatus(Long id);
    
    List<BackupMetadata> getAllBackups();
    
    List<RestoreLog> getAllRestores();
    
    DashboardResponse getDashboard();
    
    VerificationResponse verifyBackup(
            Long backupId);
    
    List<RestoreLog> getRestoreHistory(
            Long backupId);
    
    DisasterReportResponse
    getDisasterReport();
    
    void deleteBackup(
            Long backupId);
    
    StatisticsResponse
    getStatistics();
    
}