package com.disaster.backupsystem.util;

import java.time.LocalDateTime;
import java.util.List;

import com.disaster.backupsystem.entity.BackupMetadata;
import com.disaster.backupsystem.entity.BackupType;

public class BackupStrategyUtil {

    public static String determineScope(
            BackupType type,
            List<BackupMetadata> backups) {

        switch (type) {

            case FULL:

                return "FULL_DATABASE_AND_FILES";

            case INCREMENTAL:

                if (backups.isEmpty()) {
                    return "FIRST_INCREMENTAL_FULL_COPY";
                }

                return "CHANGES_SINCE_LAST_BACKUP";

            case DIFFERENTIAL:

                return "CHANGES_SINCE_LAST_FULL_BACKUP";

            default:

                return "AUTO_SCHEDULED_BACKUP";
        }
    }
}