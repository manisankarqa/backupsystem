package com.disaster.backupsystem.util;

import java.io.FileWriter;
import java.time.LocalDateTime;

public class AlertUtil {

    public static void sendAlert(
            String message) {

        try {

            FileWriter writer =
                    new FileWriter(
                            "alerts.log",
                            true);

            writer.write(
                    LocalDateTime.now()
                            + " : "
                            + message
                            + "\n");

            writer.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}