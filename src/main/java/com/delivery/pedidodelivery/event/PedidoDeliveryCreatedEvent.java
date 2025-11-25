package com.delivery.pedidodelivery.event;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class PedidoDeliveryCreatedEvent {

    private final UUID aggregateId;
    private final UUID clienteId;
    private final List<String> itens;
    private final BigDecimal total;

    public PedidoDeliveryCreatedEvent(UUID aggregateId,
                                      UUID clienteId,
                                      List<String> itens,
                                      BigDecimal total) {
        this.aggregateId = aggregateId;
        this.clienteId = clienteId;
        this.itens = itens;
        this.total = total;
    }

    public UUID getAggregateId() { return aggregateId; }
    public UUID getClienteId() { return clienteId; }
    public List<String> getItens() { return itens; }
    public BigDecimal getTotal() { return total; }
}
