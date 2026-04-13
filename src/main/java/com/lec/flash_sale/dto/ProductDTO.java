package com.lec.flash_sale.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDTO {

    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private BigDecimal seckillPrice;

    private Integer stock;

    private String mainImage; // 主图
}