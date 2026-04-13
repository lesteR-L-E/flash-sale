package com.lec.flash_sale.service.impl;

import com.lec.flash_sale.common.ResultCode;
import com.lec.flash_sale.dto.SeckillResultDTO;
import com.lec.flash_sale.entity.Product;
import com.lec.flash_sale.exception.BusinessException;
import com.lec.flash_sale.mapper.ProductMapper;
import com.lec.flash_sale.mq.SeckillProducer;
import com.lec.flash_sale.service.SeckillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.concurrent.TimeUnit;

@Service
public class SeckillServiceImp implements SeckillService {
    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private DefaultRedisScript<Long> seckillScript;

    @Autowired
    private SeckillProducer producer;

    @Autowired
    private ProductMapper productMapper;

    public SeckillResultDTO doSeckill(Long userId, Long productId) {

        String stockKey = "seckill:stock:" + productId;
        String userKey = "seckill:user:" + userId + ":" + productId;

        //防重复下单
        Boolean success = redisTemplate.opsForValue()
                .setIfAbsent(userKey, "1", 5, TimeUnit.MINUTES);

        if (Boolean.FALSE.equals(success)) {
            throw new BusinessException(ResultCode.DUPLICATE_ORDER);// 重复下单
        }

        //扣库存
        Long result = redisTemplate.execute(
                seckillScript,
                Collections.singletonList(stockKey)
        );

        if (result == 0) {
            throw new BusinessException(ResultCode.STOCK_EMPTY);
        }

        //发送MQ
        producer.send(userId, productId);

        //查询商品
        Product product = productMapper.selectById(productId);

        SeckillResultDTO dto = new SeckillResultDTO();
        dto.setProductName(product.getName());
        dto.setSeckillPrice(product.getSeckillPrice());

        return dto;
    }
}
