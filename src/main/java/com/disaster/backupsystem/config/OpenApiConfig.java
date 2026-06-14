package com.disaster.backupsystem.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI backupApi() {

        return new OpenAPI()

                .info(new Info()

                        .title(
                                "Enterprise Disaster Recovery & Backup API")

                        .version(
                                "1.0")

                        .description(
                                """
                                Enterprise backup platform supporting:

                                • Full Backup
                                • Incremental Backup
                                • Differential Backup
                                • Database Recovery
                                • File Recovery
                                • Backup Verification
                                • Disaster Simulation
                                • Health Monitoring
                                • Alert Management
                                • Backup Compression
                                • Backup Encryption
                                • Parallel Processing
                                """));
    }
}