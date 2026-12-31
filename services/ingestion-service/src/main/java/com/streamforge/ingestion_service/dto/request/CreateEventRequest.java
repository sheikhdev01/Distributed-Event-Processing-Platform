package com.streamforge.ingestion_service.dto.request;

import tools.jackson.databind.JsonNode;

public record CreateEventRequest(
    String source,
    String eventType,
    JsonNode payload
) {}