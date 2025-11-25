package com.delivery.pedidodelivery.api.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class CreatePedidoRequest {
    private UUID clienteId;
    private List<String> itens;
    private BigDecimal total;

    public UUID getClienteId() { return clienteId; }
    public List<String> getItens() { return itens; }
    public BigDecimal getTotal() { return total; }
}
