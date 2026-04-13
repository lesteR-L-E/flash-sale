package com.lec.flash_sale.service.impl;

import com.lec.flash_sale.common.ResultCode;
import com.lec.flash_sale.dto.OrderDTO;
import com.lec.flash_sale.entity.Orders;
import com.lec.flash_sale.exception.BusinessException;
import com.lec.flash_sale.mapper.OrderMapper;
import com.lec.flash_sale.mapper.ProductMapper;
import com.lec.flash_sale.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class OrderServiceImp implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private ProductMapper productMapper;

    @Transactional
    public void createOrder(Long userId, Long productId) {

        // 1️⃣ 防重复下单
        Integer count = orderMapper.countByUserAndProduct(userId, productId);
        if (count > 0) {
            return;
        }

        // 2️⃣ 查询商品价格（必须查！！！）
        Double price = productMapper.selectPriceById(productId);
        if (price == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_EXIST);
        }

        // 3️⃣ 扣库存（DB兜底）
        int update = productMapper.decreaseStock(productId);
        if (update == 0) {
            throw new BusinessException(ResultCode.STOCK_DEDUCTION_FAILED);
        }

        String productName = productMapper.selectById(productId).getName();

        // 4️⃣ 创建订单（字段必须完整）
        orderMapper.insert(
                userId,
                productName,
                productId,
                1,                  // quantity
                price,
                "CREATED"           // status
        );
    }

    @Override
    public List<OrderDTO> getBoughtList(Long userId) {
        List<Orders> orders = orderMapper.selectBoughtProducts(userId);

        List<OrderDTO> result = new ArrayList<>();

        List<Long> productIds = orders.stream()
                .map(Orders::getId)
                .toList();

        if (productIds.isEmpty()) return Collections.emptyList();

        for (Orders order : orders) {

            OrderDTO dto = new OrderDTO();

            dto.setId(order.getId());
            dto.setPrice(order.getPrice());
            dto.setStatus(order.getStatus());
            dto.setQuantity(order.getQuantity());
            dto.setUserId(order.getUserId());
            dto.setProductId(order.getProductId());
            dto.setCreateAt(order.getCreatedAt());
            dto.setPaidAt(order.getPaidAt());
            dto.setRefundedAt(order.getRefundedAt());
            dto.setProductName(order.getProductName());

            result.add(dto);
        }

        return result;
    }

    @Override
    @Transactional
    public void payOrder(Long orderId) {

        Orders order = orderMapper.selectById(orderId);

        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_EXIST);
        }

        // ❗状态校验（非常关键）
        if (!"CREATED".equals(order.getStatus())) {
            throw new BusinessException(ResultCode.ORDER_STATUS_ERROR);
        }

        // 更新状态 + 支付时间
        int rows = orderMapper.updateStatusToPaid(orderId);

        if (rows == 0) {
            throw new BusinessException(ResultCode.ORDER_STATUS_ERROR);
        }
    }

    /**
     * 取消订单（退款）
     */
    @Override
    @Transactional
    public void cancelOrder(Long orderId) {

        Orders order = orderMapper.selectById(orderId);

        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_EXIST);
        }

        // ❗只允许已支付的退款
        if (!"PAID".equals(order.getStatus())) {
            throw new BusinessException(ResultCode.ORDER_STATUS_ERROR);
        }

        // 1. 改订单状态
        int rows = orderMapper.updateStatusToRefunded(orderId);

        if (rows == 0) {
            throw new BusinessException(ResultCode.ORDER_STATUS_ERROR);
        }

        // 2. 回滚库存
        productMapper.addStock(order.getProductId(), order.getQuantity());
    }
}
