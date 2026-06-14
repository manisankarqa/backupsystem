package com.disaster.backupsystem.entity;

import java.time.LocalDateTime;
import com.disaster.backupsystem.entity.BackupType;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "backup_metadata")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BackupMetadata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private BackupType type;

    private LocalDateTime timestamp;

    private String location;

    private String status;
    
    private String backupScope;
}