package com.lec.flash_sale.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;

@Data
public class OrderDTO {
    private Long id;

    private String productName;

    private BigInteger userId;

    private BigDecimal productId;

    private Integer quantity;

    private BigDecimal price;

    private String status;

    private LocalDateTime createAt;

    private LocalDateTime paidAt;

    private LocalDateTime refundedAt;
}
