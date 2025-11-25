package com.delivery.pedidodelivery.query;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PedidoDeliveryQueryService {
    private final PedidoDeliveryRepository repository;

    public PedidoDeliveryQueryService(PedidoDeliveryRepository repository) {
        this.repository = repository;
    }

    public List<PedidoDeliveryEntity> findAll() {
        return repository.findAll();
    }

    public Optional<PedidoDeliveryEntity> findById(UUID id) {
        return repository.findById(id);
    }

    public PedidoDeliveryEntity save(PedidoDeliveryEntity entity) {
        return repository.save(entity);
    }
}
