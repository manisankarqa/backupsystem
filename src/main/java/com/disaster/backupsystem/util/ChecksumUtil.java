package com.disaster.backupsystem.util;

import java.io.FileInputStream;
import java.security.MessageDigest;

public class ChecksumUtil {

    public static String generateChecksum(String filePath) {

        try {

            MessageDigest md = MessageDigest.getInstance("SHA-256");

            FileInputStream fis = new FileInputStream(filePath);

            byte[] dataBytes = new byte[1024];

            int nread;

            while ((nread = fis.read(dataBytes)) != -1) {
                md.update(dataBytes, 0, nread);
            }

            fis.close();

            byte[] mdbytes = md.digest();

            StringBuilder sb = new StringBuilder();

            for (byte b : mdbytes) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();

        } catch (Exception e) {
            return null;
        }
    }
}