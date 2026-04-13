package com.lec.flash_sale.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Product {

    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private BigDecimal seckillPrice;

    private Integer stock;

    private Integer lockedStock;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}