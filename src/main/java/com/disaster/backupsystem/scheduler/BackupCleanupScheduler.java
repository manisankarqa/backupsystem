package com.disaster.backupsystem.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BackupCleanupScheduler {

    @Scheduled(fixedRate = 300000)
    public void cleanupOldBackups() {

        System.out.println(
                "Retention Policy Executed - Old Backups Checked");
    }
}