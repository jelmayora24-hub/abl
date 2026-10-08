package com.jeli.order.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public Queue emailQueue() {
        return new Queue("order_email_queue", true);
    }

    @Bean
    public Queue orderEventQueue() {
        return new Queue("order_event_queue", true);
    }
}
