package com.act.casetracking.domain.event;

import java.time.Instant;
import java.util.UUID;

/**
 * Marker for domain events published via the transactional outbox.
 *
 * <p>Concrete events (ReminderDue, ApprovalDecisionRecorded, CaseAssociated,
 * NotificationRequested, etc.) are added in Phase 5/6. The outbox scaffold
 * is laid down now so the publish/dispatch plumbing exists from the start.</p>
 */
public interface DomainEvent {
    UUID aggregateId();
    String type();
    Instant occurredAt();
}