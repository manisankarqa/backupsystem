package com.disaster.backupsystem.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.disaster.backupsystem.util.ParallelBackupUtil;
import com.disaster.backupsystem.service.BackupService;

@Component
public class BackupScheduler {

    @Autowired
    private BackupService backupService;

    @Scheduled(fixedRate = 60000)
    public void autoBackup() {

    	ParallelBackupUtil.executeBackupTask(
    	        () -> backupService.startBackup("AUTO"));

        System.out.println("Automatic Backup Created");
    }
}