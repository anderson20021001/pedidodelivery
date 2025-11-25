package com.delivery.pedidodelivery.query;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "pedido_delivery")
public class PedidoDeliveryEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID clienteId;

    @Lob
    @Column(nullable = false)
    private String itens; // JSON simplificado, ex: ["hamburguer","batata"]

    @Column(nullable = false)
    private BigDecimal total;

    @Column(nullable = false)
    private String status; // EX: CRIADO, EM_PREPARO, ENTREGUE

    @Column(nullable = false)
    private Instant createdAt;

    public PedidoDeliveryEntity() {}

    public PedidoDeliveryEntity(UUID id, UUID clienteId, String itens, BigDecimal total, String status, Instant createdAt) {
        this.id = id;
        this.clienteId = clienteId;
        this.itens = itens;
        this.total = total;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getClienteId() { return clienteId; }
    public void setClienteId(UUID clienteId) { this.clienteId = clienteId; }

    public String getItens() { return itens; }
    public void setItens(String itens) { this.itens = itens; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
