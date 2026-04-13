package com.lec.flash_sale.service;

import com.lec.flash_sale.dto.OrderDTO;

import java.util.List;

public interface OrderService {
    public void createOrder(Long userId, Long productId);

    List<OrderDTO> getBoughtList(Long userId);

    void payOrder(Long orderId);

    void cancelOrder(Long orderId);
}
