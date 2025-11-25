package com.delivery.pedidodelivery.event;

import java.time.Instant;
import java.util.UUID;

public abstract class BaseEvent {
    private final UUID eventId;
    private final UUID aggregateId;
    private final Instant occurredOn;
    private final long version;

    protected BaseEvent(UUID aggregateId, long version) {
        this.eventId = UUID.randomUUID();
        this.aggregateId = aggregateId;
        this.occurredOn = Instant.now();
        this.version = version;
    }

    public UUID getEventId() { return eventId; }
    public UUID getAggregateId() { return aggregateId; }
    public Instant getOccurredOn() { return occurredOn; }
    public long getVersion() { return version; }
}
