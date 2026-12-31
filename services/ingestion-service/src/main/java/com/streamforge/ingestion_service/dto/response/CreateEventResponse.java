package com.streamforge.ingestion_service.dto.response;

import java.util.UUID;

public record CreateEventResponse(
    UUID eventId,
    String status,
    String message
) {}
