package com.act.casetracking.application.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheckController {

    @GetMapping("/actuator/health")
    public String health() {
        return "{\"status\":\"UP\",\"service\":\"casetracking-api\"}";
    }

    @GetMapping("/health")
    public String simpleHealth() {
        return "OK";
    }
}