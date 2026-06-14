package com.disaster.backupsystem.util;

import java.io.*;
import java.nio.file.*;

public class FileRestoreUtil {

    private static final int BUFFER_SIZE = 8192;

    public static void restoreFiles() {

        try {

            File backupDir =
                    new File("backups/files");

            File storageDir =
                    new File("storage");

            if (!storageDir.exists()) {
                storageDir.mkdirs();
            }

            File[] files =
                    backupDir.listFiles();

            if (files == null) {
                return;
            }

            for (File file : files) {

                if (file.isFile()) {

                    copyFile(
                            file.toPath(),
                            Paths.get(
                                    storageDir.getPath(),
                                    file.getName()));
                }
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "File restore failed : "
                            + e.getMessage());
        }
    }

    private static void copyFile(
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