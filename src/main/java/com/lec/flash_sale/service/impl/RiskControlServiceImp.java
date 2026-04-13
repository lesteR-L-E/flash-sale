package com.lec.flash_sale.service.impl;

import com.lec.flash_sale.service.RiskControlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RiskControlServiceImp implements RiskControlService {
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    public void markHighRisk(Long userId) {
        stringRedisTemplate.opsForValue().set("user:risk:"+userId,"HIGH");
    }

    public boolean isHighRisk(Long userId) {
        String risk = stringRedisTemplate.opsForValue().get("user:risk:"+userId);
        return "HIGH".equals(risk);
    }

}
