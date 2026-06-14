package com.disaster.backupsystem.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/failure")
public class FailureController {

    @PostMapping("/simulate")
    public String simulateFailure() {

        return "Database Crash Simulated Successfully";
    }
}