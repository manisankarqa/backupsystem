package com.disaster.backupsystem.service.impl;

import java.time.LocalDateTime;


import com.disaster.backupsystem.util.FileRestoreUtil;
import com.disaster.backupsystem.util.ConsistencyValidationUtil;
import com.disaster.backupsystem.util.FileBackupUtil;
import java.util.Optional;
import com.disaster.backupsystem.dto.DashboardResponse;
import com.disaster.backupsystem.dto.DisasterReportResponse;
import com.disaster.backupsystem.dto.StatisticsResponse;
import com.disaster.backupsystem.dto.VerificationResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.disaster.backupsystem.util.DatabaseBackupUtil;
import com.disaster.backupsystem.entity.BackupMetadata;
import com.disaster.backupsystem.entity.RestoreLog;
import com.disaster.backupsystem.repository.BackupMetadataRepository;
import com.disaster.backupsystem.repository.RestoreLogRepository;
import com.disaster.backupsystem.service.BackupService;
import com.disaster.backupsystem.util.DatabaseRestoreUtil;
import com.disaster.backupsystem.entity.BackupType;
import com.disaster.backupsystem.util.SecureBackupUtil;
import com.disaster.backupsystem.util.AlertUtil;
import com.disaster.backupsystem.util.RetryUtil;
import java.io.File;
import java.util.List;

import com.disaster.backupsystem.util.BackupStrategyUtil;

@Service
public class BackupServiceImpl implements BackupService {

    @Autowired
    private BackupMetadataRepository backupRepository;

    @Autowired
    private RestoreLogRepository restoreRepository;
    
    @Autowired
    private RestoreLogRepository restoreLogRepository;

    @Override
    public BackupMetadata startBackup(String type) {
    	
    	
    	BackupType backupType =
    	        BackupType.valueOf(
    	                type.toUpperCase());
    	
    	switch (backupType) {

    	case FULL:

    	    System.out.println(
    	            "Backing up entire database and storage");

    	    break;

    	case INCREMENTAL:

    	    System.out.println(
    	            "Backing up changes since last backup");
    	    break;
    	    
    	    
    	case DIFFERENTIAL:

    	    System.out.println(
    	            "Backing up changes since last FULL backup");
    	    break;

        default:
            System.out.println(
                    "Executing Auto Backup");
    }
    	
    	String backupLocation =
    	        DatabaseBackupUtil.createDatabaseBackup();
    	
    	SecureBackupUtil.secureBackup(
    	        backupLocation);
    	
    	FileBackupUtil.backupStorageFiles();

    	List<BackupMetadata> previousBackups =
    	        backupRepository.findAll();

    	String scope =
    	        BackupStrategyUtil.determineScope(
    	                backupType,
    	                previousBackups);
    	
    	BackupMetadata backup = BackupMetadata.builder()
    			.type(backupType)
                .timestamp(LocalDateTime.now())
                .location(backupLocation)
                .status("COMPLETED")
                .backupScope(scope)
                .build();

        return backupRepository.save(backup);
    }

    
    
    @Override
    public BackupMetadata getBackupStatus(Long id) {

        Optional<BackupMetadata> backup = backupRepository.findById(id);

        return backup.orElse(null);
    }

    @Override
    public RestoreLog restoreBackup(Long backupId) {


        BackupMetadata backup =
                backupRepository.findById(backupId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Backup not found"));

        try {

            DatabaseRestoreUtil.restoreDatabase(
                    backup.getLocation());

        } catch (Exception e) {

            AlertUtil.sendAlert(
                    "Restore Failed : "
                            + e.getMessage());

            RetryUtil.executeWithRetry(
                    () -> DatabaseRestoreUtil
                            .restoreDatabase(
                                    backup.getLocation()),
                    3);

            AlertUtil.sendAlert(
                    "Auto Recovery Triggered");
        }
        
        if (!ConsistencyValidationUtil
                .validateBackup()) {

            throw new RuntimeException(
                    "Backup consistency validation failed");
        }

        FileRestoreUtil.restoreFiles();

        RestoreLog restoreLog =
                RestoreLog.builder()
                        .backupId(backupId)
                        .status("RESTORED")
                        .time(LocalDateTime.now())
                        .build();

        return restoreRepository.save(
                restoreLog);
    }

    @Override
    public RestoreLog getRestoreStatus(Long id) {

        Optional<RestoreLog> restoreLog = restoreRepository.findById(id);

        return restoreLog.orElse(null);
    }
    
    @Override
    public List<BackupMetadata> getAllBackups() {

        return backupRepository.findAll();
    }
    
    @Override
    public List<RestoreLog> getAllRestores() {

        return restoreLogRepository.findAll();
    }
    
    @Override
    public DashboardResponse getDashboard() {

        long totalBackups =
                backupRepository.count();

        long totalRestores =
                restoreLogRepository.count();

        long success =
                backupRepository.findAll()
                        .stream()
                        .filter(b ->
                                "COMPLETED"
                                        .equals(
                                                b.getStatus()))
                        .count();

        long failed =
                totalBackups - success;

        return DashboardResponse
                .builder()
                .totalBackups(totalBackups)
                .totalRestores(totalRestores)
                .successfulBackups(success)
                .failedBackups(failed)

                .lastBackupStatus("COMPLETED")

                .systemStatus("HEALTHY")

                .backupStorageUsage("15 MB")

                .build();
        
        
    }
    
    
    @Override
    public VerificationResponse verifyBackup(
            Long backupId) {

        BackupMetadata backup =
                backupRepository
                        .findById(backupId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Backup not found"));

        File file =
                new File(
                        backup.getLocation());

        return VerificationResponse
                .builder()
                .backupId(backupId)
                .fileExists(file.exists())
                .verified(file.exists())
                .status(
                        file.exists()
                                ? "VERIFIED"
                                : "FAILED")
                .build();
    }
    
    @Override
    public List<RestoreLog> getRestoreHistory(
            Long backupId) {

        return restoreLogRepository
                .findAll()
                .stream()
                .filter(log ->
                        log.getBackupId()
                                .equals(
                                        backupId))
                .toList();
    }
    
    @Override
    public DisasterReportResponse
    getDisasterReport() {

        return DisasterReportResponse
                .builder()
                .totalBackups(
                        backupRepository.count())
                .totalRestores(
                        restoreLogRepository.count())
                .alerts(1)
                .status("HEALTHY")
                .build();
    }
    
    @Override
    public void deleteBackup(
            Long backupId) {

        backupRepository.deleteById(
                backupId);
    }
    
    @Override
    public StatisticsResponse
    getStatistics() {

        long total =
                backupRepository.count();

        long restores =
                restoreLogRepository.count();

        long success =
                backupRepository.findAll()
                        .stream()
                        .filter(b ->
                                "COMPLETED"
                                        .equals(
                                                b.getStatus()))
                        .count();

        return StatisticsResponse
                .builder()
                .totalBackups(total)
                .totalRestores(restores)
                .successfulBackups(success)
                .failedBackups(
                        total - success)
                .activeAlerts(1)
                .build();
    }
}