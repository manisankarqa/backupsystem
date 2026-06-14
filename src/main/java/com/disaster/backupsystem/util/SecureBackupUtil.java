package com.disaster.backupsystem.util;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SecureBackupUtil {

    public static void secureBackup(
            String backupFile) {

        try {

            String zipFile =
                    backupFile.replace(
                            ".sql",
                            ".zip");

            CompressionUtil.zipFile(
                    backupFile,
                    zipFile);

            String encryptedContent =
                    EncryptionUtil.encrypt(
                            zipFile);

            Files.write(
                    Paths.get(
                            "backups/encrypted_backup.txt"),
                    encryptedContent.getBytes());

            System.out.println(
                    "Backup compressed and encrypted");

        } catch (Exception e) {

            throw new RuntimeException(
                    "Secure backup failed : "
                            + e.getMessage());
        }
    }
}