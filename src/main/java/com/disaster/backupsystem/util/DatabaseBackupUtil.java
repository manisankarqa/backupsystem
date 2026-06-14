package com.disaster.backupsystem.util;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DatabaseBackupUtil {

    private static final String MYSQL_DUMP_PATH =
            "C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysqldump.exe";

    private static final String DB_NAME =
            "disaster_backup_db";

    private static final String USERNAME =
            "root";

    private static final String PASSWORD =
            "root1234";

    public static String createDatabaseBackup() {

        try {

            String timestamp =
                    LocalDateTime.now()
                            .format(DateTimeFormatter.ofPattern(
                                    "yyyyMMdd_HHmmss"));

            String backupFile =
                    "backups/db_backup_" +
                            timestamp +
                            ".sql";

            ProcessBuilder processBuilder =
                    new ProcessBuilder(
                            MYSQL_DUMP_PATH,
                            "-u" + USERNAME,
                            "-p" + PASSWORD,
                            DB_NAME,
                            "--result-file=" + backupFile
                    );

            processBuilder.redirectErrorStream(true);

            Process process =
                    processBuilder.start();

            int exitCode =
                    process.waitFor();

            if (exitCode == 0) {

                File file =
                        new File(backupFile);

                if (file.exists()) {

                    return backupFile;
                }
            }

            throw new RuntimeException(
                    "Database backup failed");

        } catch (Exception e) {

            throw new RuntimeException(
                    "Database backup failed : "
                            + e.getMessage());
        }
    }
}