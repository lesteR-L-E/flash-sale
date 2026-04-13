package com.lec.flash_sale.runner;

import com.lec.flash_sale.entity.Product;
import com.lec.flash_sale.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StockPreloadRunner implements CommandLineRunner {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public void run(String... args) {
        preloadStock();
    }

    private void preloadStock() {
        List<Product> products = productMapper.selectAllProducts();

        for (Product product : products) {
            String key = "seckill:stock:" + product.getId();

            redisTemplate.opsForValue().set(
                    key,
                    String.valueOf(product.getStock())
            );

            System.out.println("预热商品: " + product.getId() + " 库存: " + product.getStock());
        }

        System.out.println("===== 库存预热完成 =====");
    }
}
