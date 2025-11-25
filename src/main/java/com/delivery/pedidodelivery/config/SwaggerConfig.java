package com.delivery.pedidodelivery.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI pedidoDeliveryOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("PedidoDelivery API")
                        .version("v1")
                        .description("API de exemplo para pedido de comida (Event Sourcing + CQRS)"));
    }
}
