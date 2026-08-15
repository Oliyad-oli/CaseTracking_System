package com.act.casetracking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Ministry of Revenue - Case Tracking & Management System (RCMIS)
 *
 * <p>Application entry point. {@code @EnableScheduling} powers the
 * outbox dispatcher and the BR-018 reminder scheduler (laid down in the
 * Foundation phase, populated with real handlers in Phase 5).</p>
 */
@SpringBootApplication
@EnableScheduling
public class CaseTrackingApplication {

    public static void main(String[] args) {
        SpringApplication.run(CaseTrackingApplication.class, args);
    }
}