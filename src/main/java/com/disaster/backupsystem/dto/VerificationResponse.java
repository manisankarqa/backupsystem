package com.disaster.backupsystem.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VerificationResponse {

    private Long backupId;

    private boolean fileExists;

    private boolean verified;

    private String status;
}