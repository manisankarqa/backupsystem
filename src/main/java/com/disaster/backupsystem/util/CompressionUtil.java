package com.disaster.backupsystem.util;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class CompressionUtil {

    public static void zipFile(String sourceFile,
                               String zipFile)
            throws IOException {

        FileOutputStream fos =
                new FileOutputStream(zipFile);

        ZipOutputStream zos =
                new ZipOutputStream(fos);

        File fileToZip =
                new File(sourceFile);

        FileInputStream fis =
                new FileInputStream(fileToZip);

        ZipEntry zipEntry =
                new ZipEntry(fileToZip.getName());

        zos.putNextEntry(zipEntry);

        byte[] bytes =
                new byte[1024];

        int length;

        while ((length = fis.read(bytes)) >= 0) {
            zos.write(bytes, 0, length);
        }

        zos.close();
        fis.close();
    }
}