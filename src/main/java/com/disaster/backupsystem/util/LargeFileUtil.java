package com.disaster.backupsystem.util;

import java.io.*;

public class LargeFileUtil {

    private static final int BUFFER_SIZE = 8192;

    public static void copyLargeFile(
            String source,
            String destination)
            throws IOException {

        try (
                BufferedInputStream in =
                        new BufferedInputStream(
                                new FileInputStream(source));

                BufferedOutputStream out =
                        new BufferedOutputStream(
                                new FileOutputStream(destination))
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