package com.disaster.backupsystem.util;

import java.io.File;

public class DatabaseRestoreUtil {

    private static final String MYSQL_PATH =
            "C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysql.exe";

    private static final String DB_NAME =
            "disaster_backup_db";

    private static final String USERNAME =
            "root";

    private static final String PASSWORD =
            "root1234";

    public static void restoreDatabase(String backupFile) {

        try {

            File sqlFile = new File(backupFile);

            if (!sqlFile.exists()) {
                throw new RuntimeException("Backup file not found");
            }

            ProcessBuilder pb =
                    new ProcessBuilder(
                            MYSQL_PATH,
                            "-u" + USERNAME,
                            "-p" + PASSWORD,
                            DB_NAME
                    );

            pb.redirectInput(sqlFile);

            Process process =
                    pb.start();

            int exitCode =
                    process.waitFor();

            if (exitCode != 0) {
                throw new RuntimeException(
                        "Database restore failed. Exit code: "
                                + exitCode);
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Restore failed : "
                            + e.getMessage());
        }
    }
}