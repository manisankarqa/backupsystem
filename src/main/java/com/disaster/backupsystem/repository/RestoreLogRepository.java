package com.disaster.backupsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.disaster.backupsystem.entity.RestoreLog;

public interface RestoreLogRepository
        extends JpaRepository<RestoreLog, Long> {

}