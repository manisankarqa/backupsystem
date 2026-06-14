package com.disaster.backupsystem.util;

import java.io.*;
import java.nio.file.*;

public class FileBackupUtil {

    private static final int BUFFER_SIZE = 8192;

    public static void backupStorageFiles() {

        try {

            File sourceDir =
                    new File("storage");

            File targetDir =
                    new File("backups/files");

            if (!targetDir.exists()) {
                targetDir.mkdirs();
            }

            File[] files =
                    sourceDir.listFiles();

            if (files == null) {
                return;
            }

            for (File file : files) {

                if (file.isFile()) {

                    copyLargeFile(
                            file.toPath(),
                            Paths.get(
                                    targetDir.getPath(),
                                    file.getName()));
                }
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "File backup failed : "
                            + e.getMessage());
        }
    }

    private static void copyLargeFile(
            Path source,
            Path destination)
            throws IOException {

        try (
                BufferedInputStream in =
                        new BufferedInputStream(
                                Files.newInputStream(source));

                BufferedOutputStream out =
                        new BufferedOutputStream(
                                Files.newOutputStream(destination))
        ) {

            byte[] buffer =
                    new byte[BUFFER_SIZE];

            int bytesRead;

            while ((bytesRead =
                    in.read(buffer)) != -1) {

                out.write(
                        buffer,
                        0,
                        bytesRead);
            }
        }
    }
}