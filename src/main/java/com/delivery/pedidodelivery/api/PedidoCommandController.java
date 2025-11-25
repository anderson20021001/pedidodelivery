package com.delivery.pedidodelivery.api;

import com.delivery.pedidodelivery.api.dto.CreatePedidoRequest;
import com.delivery.pedidodelivery.command.CreatePedidoDeliveryCommand;
import com.delivery.pedidodelivery.command.service.PedidoCommandService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoCommandController {

    private final PedidoCommandService service;

    public PedidoCommandController(PedidoCommandService service) {
        this.service = service;
    }

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> createPedido(@RequestBody CreatePedidoRequest request) {

        UUID aggregateId = UUID.randomUUID(); // sempre único

        CreatePedidoDeliveryCommand cmd = new CreatePedidoDeliveryCommand(
                aggregateId,
                request.getClienteId() != null ? request.getClienteId() : UUID.randomUUID(),
                request.getItens(),
                request.getTotal()
        );

        return service.createPedido(cmd)
                .thenApply(r -> ResponseEntity.ok("Pedido criado. AggregateId: " + aggregateId))
                .exceptionally(ex -> ResponseEntity.badRequest()
                        .body("Erro ao enviar comando: " + ex.getMessage()));
    }
}
