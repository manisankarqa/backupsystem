package com.disaster.backupsystem.util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileUtil {

    public static void createBackupFile(String path, String content)
            throws IOException {

        File file = new File(path);

        if (!file.exists()) {
            file.createNewFile();
        }

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(content);
        }
    }
}