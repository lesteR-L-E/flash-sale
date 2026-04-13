package com.lec.flash_sale.service;

import com.lec.flash_sale.dto.SeckillResultDTO;

public interface SeckillService {
    public SeckillResultDTO doSeckill(Long userId, Long productId);
}
