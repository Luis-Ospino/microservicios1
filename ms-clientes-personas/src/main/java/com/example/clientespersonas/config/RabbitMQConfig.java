package com.example.clientespersonas.config;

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
    public static final String CLIENTES_QUEUE = "clientes-queue";
    public static final String PERSONAS_QUEUE = "personas-queue";
    public static final String EVENTOS_QUEUE = "eventos-queue";

    // Exchanges
    public static final String CLIENTES_EXCHANGE = "clientes-exchange";
    public static final String PERSONAS_EXCHANGE = "personas-exchange";
    public static final String EVENTOS_EXCHANGE = "eventos-exchange";

    // Routing Keys
    public static final String CLIENTES_ROUTING_KEY = "cliente.*";
    public static final String PERSONAS_ROUTING_KEY = "persona.*";
    public static final String EVENTOS_ROUTING_KEY = "evento.*";

    // Declaración de Queues
    @Bean
    public Queue clientesQueue() {
        return new Queue(CLIENTES_QUEUE, true, false, false);
    }

    @Bean
    public Queue personasQueue() {
        return new Queue(PERSONAS_QUEUE, true, false, false);
    }

    @Bean
    public Queue eventosQueue() {
        return new Queue(EVENTOS_QUEUE, true, false, false);
    }

    // Declaración de Exchanges
    @Bean
    public TopicExchange clientesExchange() {
        return new TopicExchange(CLIENTES_EXCHANGE, true, false);
    }

    @Bean
    public TopicExchange personasExchange() {
        return new TopicExchange(PERSONAS_EXCHANGE, true, false);
    }

    @Bean
    public TopicExchange eventosExchange() {
        return new TopicExchange(EVENTOS_EXCHANGE, true, false);
    }

    // Bindings
    @Bean
    public Binding clientesBinding(Queue clientesQueue, TopicExchange clientesExchange) {
        return BindingBuilder.bind(clientesQueue).to(clientesExchange).with(CLIENTES_ROUTING_KEY);
    }

    @Bean
    public Binding personasBinding(Queue personasQueue, TopicExchange personasExchange) {
        return BindingBuilder.bind(personasQueue).to(personasExchange).with(PERSONAS_ROUTING_KEY);
    }

    @Bean
    public Binding eventosBinding(Queue eventosQueue, TopicExchange eventosExchange) {
        return BindingBuilder.bind(eventosQueue).to(eventosExchange).with(EVENTOS_ROUTING_KEY);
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
