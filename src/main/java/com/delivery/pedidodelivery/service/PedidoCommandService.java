package com.delivery.pedidodelivery.command.service;

import com.delivery.pedidodelivery.command.CreatePedidoDeliveryCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

@Service
public class PedidoCommandService {
    private final CommandGateway commandGateway;

    public PedidoCommandService(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    public CompletableFuture<Object> createPedido(CreatePedidoDeliveryCommand command) {
        Objects.requireNonNull(command, "command não pode ser nulo");
        return commandGateway.send(command);
    }
}
