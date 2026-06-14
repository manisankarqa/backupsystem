package com.disaster.backupsystem.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HealthResponse {

    private String database;

    private String storage;

    private String scheduler;
}