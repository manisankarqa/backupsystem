package com.disaster.backupsystem.util;

public class RetryUtil {

    public static void executeWithRetry(
            Runnable task,
            int maxRetries) {

        int attempt = 0;

        while (attempt < maxRetries) {

            try {

                task.run();

                return;

            } catch (Exception e) {

                attempt++;

                System.out.println(
                        "Retry Attempt : " + attempt);
            }
        }
    }
}