package com.lec.flash_sale.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SeckillResultDTO {
    private String productName;
    private BigDecimal seckillPrice;

    // getter / setter
}
