package com.act.casetracking.application.outbox;

import com.act.casetracking.persistence.adapter.OutboxEventRepository;
import com.act.casetracking.persistence.jpa.OutboxEventEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Consumer;

/**
 * Scheduled dispatcher that drains the outbox table.
 *
 * <p>In this Foundation phase the dispatcher only marks {@code dispatched=true}
 * after a no-op call. Real handlers (email/SMS, notification, reminder) are
 * wired in Phase 5/6; the plumbing for topic-based dispatch is in place.</p>
 */
@Service
public class OutboxDispatcher {

    private static final Logger log = LoggerFactory.getLogger(OutboxDispatcher.class);

    private final OutboxEventRepository repository;

    public OutboxDispatcher(OutboxEventRepository repository) {
        this.repository = repository;
    }

    @Scheduled(fixedDelayString = "${app.outbox.poll-ms:5000}")
    @Transactional
    public void dispatchPending() {
        List<OutboxEventEntity> pending = repository.findTop100ByDispatchedFalseOrderByCreatedAtAsc();
        if (pending.isEmpty()) {
            return;
        }
        log.info("Outbox: draining {} pending event(s)", pending.size());
        pending.forEach(evt -> dispatch(evt, e -> {}));
    }

    /**
     * Placeholder topic dispatch. Later phases map an event_type to a real
     * handler (CorrespondenceService for BR-019, ReminderService for BR-018).
     */
    private void dispatch(OutboxEventEntity event, Consumer<OutboxEventEntity> handler) {
        try {
            handler.accept(event);
            event.markDispatched();
            repository.save(event);
        } catch (Exception e) {
            log.error("Outbox dispatch failed for event {}: {}", event.getId(), e.getMessage());
            event.markFailed(e.getMessage());
            repository.save(event);
        }
    }
}