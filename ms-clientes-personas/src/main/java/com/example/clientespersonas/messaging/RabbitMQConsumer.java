package com.example.clientespersonas.messaging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RabbitMQConsumer {

    @RabbitListener(queues = "${spring.rabbitmq.queue.clientes:clientes-queue}")
    public void consumeClientesMessage(String message) {
        log.info("Mensaje recibido de clientes-queue: {}", message);
        // Implementar lógica de consumo
    }

    @RabbitListener(queues = "${spring.rabbitmq.queue.personas:personas-queue}")
    public void consumePersonasMessage(String message) {
        log.info("Mensaje recibido de personas-queue: {}", message);
        // Implementar lógica de consumo
    }

    @RabbitListener(queues = "${spring.rabbitmq.queue.eventos:eventos-queue}")
    public void consumeEventosMessage(String message) {
        log.info("Mensaje recibido de eventos-queue: {}", message);
        // Implementar lógica de consumo
    }
}
