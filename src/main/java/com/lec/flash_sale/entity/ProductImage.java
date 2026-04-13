package com.lec.flash_sale.entity;

import lombok.Data;

@Data
public class ProductImage {

    private Long id;

    private Long productId;

    private String imageUrl;

    private Integer sort;

    private Integer isMain;
}