package com.lec.flash_sale.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;

@Data
public class Orders {
    private Long id;

    private BigInteger userId;

    private BigDecimal productId;

    private String productName;

    private Integer quantity;

    private BigDecimal price;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime paidAt;

    private LocalDateTime refundedAt;
}