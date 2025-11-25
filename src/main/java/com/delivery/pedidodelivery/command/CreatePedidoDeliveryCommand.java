package com.delivery.pedidodelivery.command;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class CreatePedidoDeliveryCommand extends BaseCommand {

    private final UUID clienteId;
    private final List<String> itens;
    private final BigDecimal total;

    public CreatePedidoDeliveryCommand(UUID aggregateId,
                                       UUID clienteId,
                                       List<String> itens,
                                       BigDecimal total) {
        super(aggregateId);
        this.clienteId = clienteId;
        this.itens = itens;
        this.total = total;
    }

    public UUID getClienteId() { return clienteId; }
    public List<String> getItens() { return itens; }
    public BigDecimal getTotal() { return total; }
}
