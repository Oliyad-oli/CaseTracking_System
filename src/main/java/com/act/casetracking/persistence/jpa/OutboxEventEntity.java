package com.act.casetracking.persistence.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

/**
 * Outbox table JPA mapping (V1__baseline.sql). Same-transaction durability
 * for fire-and-forget domain events (BR-018/BR-019 dispatch).
 */
@Entity
@Table(name = "outbox_event")
public class OutboxEventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "event_type", nullable = false, length = 120)
    private String eventType;

    @Column(name = "aggregate_id")
    private UUID aggregateId;

    @Column(name = "payload", nullable = false, columnDefinition = "jsonb")
    private String payload;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "dispatched", nullable = false)
    private boolean dispatched = false;

    @Column(name = "dispatched_at")
    private Instant dispatchedAt;

    @Column(name = "error_message")
    private String errorMessage;

    protected OutboxEventEntity() {
        // for JPA
    }

    public OutboxEventEntity(String eventType, UUID aggregateId, String payload) {
        this.eventType = eventType;
        this.aggregateId = aggregateId;
        this.payload = payload;
        this.createdAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public String getEventType() {
        return eventType;
    }

    public UUID getAggregateId() {
        return aggregateId;
    }

    public String getPayload() {
        return payload;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public boolean isDispatched() {
        return dispatched;
    }

    public Instant getDispatchedAt() {
        return dispatchedAt;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void markDispatched() {
        this.dispatched = true;
        this.dispatchedAt = Instant.now();
    }

    public void markFailed(String message) {
        this.errorMessage = message;
    }
}