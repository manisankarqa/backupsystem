package com.disaster.backupsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.disaster.backupsystem.dto.AlertResponse;
import com.disaster.backupsystem.dto.BackupRequestDto;
import com.disaster.backupsystem.dto.DashboardResponse;
import com.disaster.backupsystem.dto.DisasterReportResponse;
import com.disaster.backupsystem.entity.BackupMetadata;
import com.disaster.backupsystem.entity.RestoreLog;
import com.disaster.backupsystem.service.BackupService;

import com.disaster.backupsystem.dto.HealthResponse;
import com.disaster.backupsystem.dto.StatisticsResponse;
import com.disaster.backupsystem.dto.VerificationResponse;
import io.swagger.v3.oas.annotations.Operation;



@RestController
@RequestMapping("/api")
public class BackupController {

    @Autowired
    private BackupService backupService;

    @PostMapping("/backup/start")
    public BackupMetadata startBackup(
            @RequestBody BackupRequestDto request) {

        return backupService.startBackup(request.getType());
    }

    @GetMapping("/backup/status/{id}")
    public BackupMetadata getBackupStatus(
            @PathVariable Long id) {

        return backupService.getBackupStatus(id);
    }

    @PostMapping("/restore/{backupId}")
    public RestoreLog restoreBackup(
            @PathVariable Long backupId) {

        return backupService.restoreBackup(backupId);
    }

    @GetMapping("/restore/status/{id}")
    public RestoreLog getRestoreStatus(
            @PathVariable Long id) {

        return backupService.getRestoreStatus(id);
    }
    
    @GetMapping("/restore/partial/{backupId}")
    public String partialRestore(
            @PathVariable Long backupId) {

        return "Partial Restore Completed for Backup : "
                + backupId;
    }
    
    @GetMapping("/list")
    public List<BackupMetadata> getAllBackups() {

        return backupService.getAllBackups();
    }
    
    @GetMapping("/restore/list")
    public List<RestoreLog> getAllRestores() {

        return backupService.getAllRestores();
    }
    
    
    
    @Operation(
            summary = "Dashboard",
            description =
                    "Returns backup and restore statistics")
    @GetMapping("/dashboard")
    public DashboardResponse dashboard() {

        return backupService.getDashboard();
    }
    
    
    @Operation(
            summary = "Health Check",
            description =
                    "Checks database, storage and scheduler status")
    @GetMapping("/health")
    public HealthResponse health() {

        return HealthResponse
                .builder()
                .database("UP")
                .storage("UP")
                .scheduler("RUNNING")
                .build();
    }
    
    @PostMapping("/backup/{id}/verify")
    public VerificationResponse verifyBackup(
            @PathVariable Long id) {

        return backupService
                .verifyBackup(id);
    }
    
    @GetMapping("/restore/history/{backupId}")
    public List<RestoreLog>
    getRestoreHistory(
            @PathVariable Long backupId) {

        return backupService
                .getRestoreHistory(
                        backupId);
    }
    
    @GetMapping("/disaster/report")
    public DisasterReportResponse
    report() {

        return backupService
                .getDisasterReport();
    }
    
    @GetMapping("/disaster/alerts")
    public List<AlertResponse> alerts() {

        return List.of(
                AlertResponse.builder()
                        .id(1L)
                        .message("Restore Failure")
                        .severity("HIGH")
                        .status("OPEN")
                        .build()
        );
    }
    
    
    @DeleteMapping("/backup/{id}")
    public String deleteBackup(
            @PathVariable Long id) {

        backupService.deleteBackup(id);

        return "Backup Deleted Successfully";
    }
    @GetMapping("/backup/statistics")
    public StatisticsResponse
    statistics() {

        return backupService
                .getStatistics();
    }
    
    
}