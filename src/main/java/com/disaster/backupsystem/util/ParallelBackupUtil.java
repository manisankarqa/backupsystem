package com.disaster.backupsystem.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ParallelBackupUtil {

    private static final ExecutorService executor =
            Executors.newFixedThreadPool(2);

    public static void executeBackupTask(Runnable task) {

        executor.submit(task);
    }
}