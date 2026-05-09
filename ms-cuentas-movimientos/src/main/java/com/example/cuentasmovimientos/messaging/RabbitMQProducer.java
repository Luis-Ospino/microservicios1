package com.example.cuentasmovimientos.messaging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RabbitMQProducer {

    private final RabbitTemplate rabbitTemplate;

    public RabbitMQProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(String exchange, String routingKey, Object message) {
        try {
            rabbitTemplate.convertAndSend(exchange, routingKey, message);
            log.info("Mensaje enviado a {}:{} - {}", exchange, routingKey, message.getClass().getSimpleName());
        } catch (Exception e) {
            log.error("Error enviando mensaje a {}:{}", exchange, routingKey, e);
            throw new RuntimeException("Error enviando mensaje a RabbitMQ", e);
        }
    }
}
