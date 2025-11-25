package com.delivery.pedidodelivery.api;

import com.delivery.pedidodelivery.query.PedidoDeliveryEntity;
import com.delivery.pedidodelivery.query.PedidoDeliveryQueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoQueryController {

    private final PedidoDeliveryQueryService queryService;

    public PedidoQueryController(PedidoDeliveryQueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping
    public ResponseEntity<List<PedidoDeliveryEntity>> listAll() {
        return ResponseEntity.ok(queryService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDeliveryEntity> getById(@PathVariable UUID id) {
        return queryService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
