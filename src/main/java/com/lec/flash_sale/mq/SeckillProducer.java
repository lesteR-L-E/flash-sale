package com.lec.flash_sale.mq;

import com.lec.flash_sale.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SeckillProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void send(Long userId, Long productId) {
        String message = userId + ":" + productId;
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.QUEUE,
                message
        );
    }
}
