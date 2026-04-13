package com.lec.flash_sale.mq;

import com.lec.flash_sale.config.RabbitMQConfig;
import com.lec.flash_sale.service.OrderService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SeckillConsumer {

    @Autowired
    private OrderService orderService;

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receive(String message) {

        String[] arr = message.split(":");
        Long userId = Long.valueOf(arr[0]);
        Long productId = Long.valueOf(arr[1]);

        // 写订单
        orderService.createOrder(userId, productId);
    }
}
