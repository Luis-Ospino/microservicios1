package com.example.cuentasmovimientos.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Queues
    public static final String CUENTAS_QUEUE = "cuentas-queue";
    public static final String MOVIMIENTOS_QUEUE = "movimientos-queue";
    public static final String TRANSACCIONES_QUEUE = "transacciones-queue";

    // Exchanges
    public static final String CUENTAS_EXCHANGE = "cuentas-exchange";
    public static final String MOVIMIENTOS_EXCHANGE = "movimientos-exchange";
    public static final String TRANSACCIONES_EXCHANGE = "transacciones-exchange";

    // Routing Keys
    public static final String CUENTAS_ROUTING_KEY = "cuenta.*";
    public static final String MOVIMIENTOS_ROUTING_KEY = "movimiento.*";
    public static final String TRANSACCIONES_ROUTING_KEY = "transaccion.*";

    // Declaración de Queues
    @Bean
    public Queue cuentasQueue() {
        return new Queue(CUENTAS_QUEUE, true, false, false);
    }

    @Bean
    public Queue movimientosQueue() {
        return new Queue(MOVIMIENTOS_QUEUE, true, false, false);
    }

    @Bean
    public Queue transaccionesQueue() {
        return new Queue(TRANSACCIONES_QUEUE, true, false, false);
    }

    // Declaración de Exchanges
    @Bean
    public TopicExchange cuentasExchange() {
        return new TopicExchange(CUENTAS_EXCHANGE, true, false);
    }

    @Bean
    public TopicExchange movimientosExchange() {
        return new TopicExchange(MOVIMIENTOS_EXCHANGE, true, false);
    }

    @Bean
    public TopicExchange transaccionesExchange() {
        return new TopicExchange(TRANSACCIONES_EXCHANGE, true, false);
    }

    // Bindings
    @Bean
    public Binding cuentasBinding(Queue cuentasQueue, TopicExchange cuentasExchange) {
        return BindingBuilder.bind(cuentasQueue).to(cuentasExchange).with(CUENTAS_ROUTING_KEY);
    }

    @Bean
    public Binding movimientosBinding(Queue movimientosQueue, TopicExchange movimientosExchange) {
        return BindingBuilder.bind(movimientosQueue).to(movimientosExchange).with(MOVIMIENTOS_ROUTING_KEY);
    }

    @Bean
    public Binding transaccionesBinding(Queue transaccionesQueue, TopicExchange transaccionesExchange) {
        return BindingBuilder.bind(transaccionesQueue).to(transaccionesExchange).with(TRANSACCIONES_ROUTING_KEY);
    }

    // Message Converter
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    // RabbitTemplate
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         MessageConverter messageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter);
        return template;
    }
}
