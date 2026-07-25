package com.studsis.stud_sis.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/")
    public String index() {
        return "Stud-SIS API is running";
    }

    @GetMapping("/api/health")
    public String health() {
        return "ok";
    }

}
