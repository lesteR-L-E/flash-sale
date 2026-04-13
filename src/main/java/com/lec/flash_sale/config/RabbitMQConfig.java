package com.lec.flash_sale.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.amqp.core.Queue;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE = "seckill.queue";

    @Bean
    public Queue seckillQueue() {
        return new Queue(QUEUE);
    }
}
