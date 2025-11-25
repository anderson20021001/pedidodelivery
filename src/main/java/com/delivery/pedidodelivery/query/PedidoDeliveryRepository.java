package com.delivery.pedidodelivery.query;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PedidoDeliveryRepository extends JpaRepository<PedidoDeliveryEntity, UUID> {
}
