package com.act.casetracking.application.outbox;

import com.act.casetracking.domain.event.DomainEvent;
import com.act.casetracking.persistence.adapter.OutboxEventRepository;
import com.act.casetracking.persistence.jpa.OutboxEventEntity;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Publishes a {@link DomainEvent} to the transactional outbox.
 *
 * <p>Called from within the same DB transaction as the business mutation,
 * so the event is persisted atomically with the change it describes
 * (outbox pattern). The {@link OutboxDispatcher} later delivers it.</p>
 */
@Service
public class OutboxPublisher {

    private final OutboxEventRepository repository;
    private final ObjectMapper objectMapper;

    public OutboxPublisher(OutboxEventRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public void publish(DomainEvent event) {
        try {
            String payload = objectMapper.writeValueAsString(event);
            repository.save(new OutboxEventEntity(event.type(), event.aggregateId(), payload));
        } catch (Exception e) {
            throw new IllegalStateException("Failed to serialize outbox event " + event.type(), e);
        }
    }
}