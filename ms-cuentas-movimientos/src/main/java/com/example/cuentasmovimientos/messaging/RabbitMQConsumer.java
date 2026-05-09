package com.example.cuentasmovimientos.messaging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RabbitMQConsumer {

    @RabbitListener(queues = "${spring.rabbitmq.queue.cuentas:cuentas-queue}")
    public void consumeCuentasMessage(String message) {
        log.info("Mensaje recibido de cuentas-queue: {}", message);
        // Implementar lógica de consumo
    }

    @RabbitListener(queues = "${spring.rabbitmq.queue.movimientos:movimientos-queue}")
    public void consumeMovimientosMessage(String message) {
        log.info("Mensaje recibido de movimientos-queue: {}", message);
        // Implementar lógica de consumo
    }

    @RabbitListener(queues = "${spring.rabbitmq.queue.transacciones:transacciones-queue}")
    public void consumeTransaccionesMessage(String message) {
        log.info("Mensaje recibido de transacciones-queue: {}", message);
        // Implementar lógica de consumo
    }
}
