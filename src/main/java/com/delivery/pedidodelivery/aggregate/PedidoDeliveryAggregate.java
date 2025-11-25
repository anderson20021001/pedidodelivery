package com.delivery.pedidodelivery.aggregate;

import com.delivery.pedidodelivery.command.CreatePedidoDeliveryCommand;
import com.delivery.pedidodelivery.event.PedidoDeliveryCreatedEvent;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Aggregate
public class PedidoDeliveryAggregate {

    @AggregateIdentifier
    private UUID id;

    private UUID clienteId;
    private List<String> itens;
    private BigDecimal total;

    protected PedidoDeliveryAggregate() {}

    @CommandHandler
    public PedidoDeliveryAggregate(CreatePedidoDeliveryCommand cmd) {

        if (cmd.getTotal() == null || cmd.getTotal().signum() < 0) {
            throw new IllegalArgumentException("Valor total inválido");
        }

        var event = new PedidoDeliveryCreatedEvent(
                cmd.getAggregateId(),
                cmd.getClienteId(),
                cmd.getItens(),
                cmd.getTotal()
        );

        AggregateLifecycle.apply(event);
    }

    @EventSourcingHandler
    public void on(PedidoDeliveryCreatedEvent event) {
        this.id = event.getAggregateId();
        this.clienteId = event.getClienteId();
        this.itens = event.getItens();
        this.total = event.getTotal();
    }
}
