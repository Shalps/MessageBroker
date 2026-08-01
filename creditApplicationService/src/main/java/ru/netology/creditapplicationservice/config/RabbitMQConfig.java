package ru.netology.creditapplicationservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    @Value("${credit.rabbitmq.queue}")
    private String queName;
    @Value("${credit.rabbitmq.exchange}")
    private String exchangeName;
    @Value("${credit.rabbitmq.routing-key}")
    private String routingKey;

    @Bean
    public Queue queue() {
        return QueueBuilder.durable(queName).build();
    }

    @Bean
    public DirectExchange exchange() {
        return ExchangeBuilder.directExchange(exchangeName).durable(true).build();
    }

    @Bean
    public Binding binding(Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(routingKey);
    }

    @Bean
    public MessageConverter jsonMessageConverter(){
        return new JacksonJsonMessageConverter();
    }


}

