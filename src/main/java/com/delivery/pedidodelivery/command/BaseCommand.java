package com.delivery.pedidodelivery.command;

import java.time.Instant;
import java.util.UUID;

public abstract class BaseCommand {
    private final UUID commandId;
    private final UUID aggregateId;
    private final Instant issuedAt;

    protected BaseCommand(UUID aggregateId) {
        this.commandId = UUID.randomUUID();
        this.aggregateId = aggregateId;
        this.issuedAt = Instant.now();
    }

    public UUID getCommandId() { return commandId; }
    public UUID getAggregateId() { return aggregateId; }
    public Instant getIssuedAt() { return issuedAt; }
}
