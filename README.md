# Enterprise Disaster Recovery & Backup System

## Overview

Enterprise Disaster Recovery & Backup System is a Spring Boot application designed to provide reliable backup, restore, monitoring, and disaster recovery capabilities for databases and file storage systems.

The system supports multiple backup strategies, automated scheduling, backup verification, recovery workflows, disaster simulation, monitoring dashboards, and health checks.

---

## Features

### Backup Management

- Full Backup
- Incremental Backup
- Differential Backup
- Automatic Scheduled Backup
- Manual Backup Trigger
- Backup Verification
- Backup Statistics
- Backup Dashboard

### Database Backup

- MySQL Database Backup
- Schema Backup
- Data Backup
- Database Restore

### File Backup

- File Storage Backup
- Secondary Backup Location
- PDF Backup Support
- Excel Backup Support
- Document Backup Support
- File Restore

### Security

- Backup Compression
- Backup Encryption
- Backup Integrity Verification

### Disaster Recovery

- Partial Restore
- Full Restore
- Auto Recovery Workflow
- Failure Simulation
- Alert Generation

### Monitoring

- Health Check API
- Disaster Report API
- Dashboard API
- Alert API

### Performance

- Parallel Backup Processing
- Scheduled Backup Execution
- Logging and Monitoring

---

## Technologies Used

### Backend

- Java 17
- Spring Boot 3
- Spring Data JPA
- Hibernate

### Database

- MySQL 8

### Documentation

- Swagger / OpenAPI

### Build Tool

- Maven

### Testing

- Postman

### Version Control

- Git
- GitHub

---

## Project Structure

```text
src/main/java

controller
service
service.impl
repository
entity
dto
config
scheduler
exception
util
```

---

## API Endpoints

### Backup APIs

| Method | Endpoint |
|----------|----------|
| POST | /api/backup/start |
| POST | /api/backup/{id}/verify |
| GET | /api/backup/status/{id} |
| GET | /api/list |
| GET | /api/dashboard |
| GET | /api/backup/statistics |
| DELETE | /api/backup/{id} |

---

### Restore APIs

| Method | Endpoint |
|----------|----------|
| POST | /api/restore/{backupId} |
| GET | /api/restore/status/{id} |
| GET | /api/restore/partial/{backupId} |
| GET | /api/restore/list |
| GET | /api/restore/history/{backupId} |

---

### Disaster Recovery APIs

| Method | Endpoint |
|----------|----------|
| GET | /api/health |
| GET | /api/disaster/report |
| GET | /api/disaster/alerts |
| POST | /api/failure/simulate |

---

## Backup Strategies

### Full Backup

Creates a complete copy of database and storage files.

### Incremental Backup

Backs up only the changes made since the last backup.

### Differential Backup

Backs up all changes since the last full backup.

---

## Recovery Features

- Database Recovery
- File Recovery
- Partial Recovery
- Auto Recovery Workflow
- Restore History Tracking

---

## Monitoring Features

- Backup Dashboard
- System Health Check
- Disaster Recovery Reports
- Alert Monitoring
- Backup Statistics

---

## Security Features

- Backup Encryption
- Backup Compression
- Backup Validation
- Integrity Verification

---

## Testing

The APIs were tested using:

- Swagger UI
- Postman

---

## Future Enhancements

- Cloud Storage Integration
- AWS S3 Backup Support
- Email Notifications
- Backup Scheduling UI
- Real-Time Monitoring Dashboard
- Multi-Region Replication

---

## Author

Developed using Java, Spring Boot, MySQL, Swagger, Maven, and Postman.
## Disaster Recovery Objectives

### Recovery Point Objective (RPO)

The system performs automated backups every 1 minute.

**Target RPO:** 1 Minute

This ensures that in the event of a disaster, a maximum of one minute of data may be lost.

---

### Recovery Time Objective (RTO)

The system supports automated database and file recovery workflows.

**Target RTO:** Less than 5 Minutes

This ensures rapid restoration of services after a failure or disaster event.