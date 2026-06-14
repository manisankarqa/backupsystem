package com.disaster.backupsystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.disaster.backupsystem.entity.BackupMetadata;
import com.disaster.backupsystem.entity.BackupType;

public interface BackupMetadataRepository
        extends JpaRepository<BackupMetadata, Long> {

    Optional<BackupMetadata>
    findTopByOrderByTimestampDesc();

    List<BackupMetadata>
    findByTypeOrderByTimestampDesc(
            BackupType type);
}