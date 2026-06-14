package com.disaster.backupsystem.util;

import java.io.File;

public class ConsistencyValidationUtil {

    public static boolean validateBackup() {

        File backupFolder =
                new File("backups/files");

        File storageFolder =
                new File("storage");

        if (!backupFolder.exists()) {
            return false;
        }

        if (!storageFolder.exists()) {
            return false;
        }

        File[] backupFiles =
                backupFolder.listFiles();

        File[] storageFiles =
                storageFolder.listFiles();

        if (backupFiles == null ||
                storageFiles == null) {

            return false;
        }

        return backupFiles.length > 0;
    }
}