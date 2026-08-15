package com.act.casetracking.persistence.adapter;

import com.act.casetracking.persistence.jpa.OutboxEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

/**
 * Repository for the transactional outbox.
 */
public interface OutboxEventRepository extends JpaRepository<OutboxEventEntity, UUID> {

    List<OutboxEventEntity> findTop100ByDispatchedFalseOrderByCreatedAtAsc();

    @Modifying
    @Query("update OutboxEventEntity o set o.dispatched = true, o.dispatchedAt = CURRENT_TIMESTAMP where o.id = :id")
    int markDispatched(@Param("id") UUID id);
}