package com.streamforge.ingestion_service.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "outbox_events")
public class OutboxEventEntity {
    @Id
    private UUID id;

    private String source;
    private String eventType;
    private String status;

    @Column(columnDefinition = "jsonb")
    private String payload;
}
