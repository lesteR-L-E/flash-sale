package com.lec.flash_sale.service.impl;

import com.lec.flash_sale.common.ResultCode;
import com.lec.flash_sale.dto.OrderDTO;
import com.lec.flash_sale.dto.ProductCreateDTO;
import com.lec.flash_sale.dto.ProductDTO;
import com.lec.flash_sale.entity.Orders;
import com.lec.flash_sale.entity.Product;
import com.lec.flash_sale.entity.ProductImage;
import com.lec.flash_sale.exception.BusinessException;
import com.lec.flash_sale.mapper.OrderMapper;
import com.lec.flash_sale.mapper.ProductImageMapper;
import com.lec.flash_sale.mapper.ProductMapper;
import com.lec.flash_sale.service.ProductImageService;
import com.lec.flash_sale.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductServiceImp implements ProductService {
    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private ProductImageService productImageService;

    @Autowired
    private ProductImageMapper productImageMapper;

    @Autowired
    private OrderMapper orderMapper;

    public Product createProduct(ProductCreateDTO dto) {

        if (dto.getSeckillPrice() != null &&
                dto.getSeckillPrice().compareTo(dto.getPrice()) > 0) {
            throw new BusinessException(ResultCode.SECKILL_PRICE_HIGHER_THAN_ORIGINAL);
        }

        if (dto.getStartTime() != null && dto.getEndTime() != null &&
                dto.getStartTime().isAfter(dto.getEndTime())) {
            throw new BusinessException(ResultCode.START_TIME_AFTER_END_TIME);
        }

        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setSeckillPrice(dto.getSeckillPrice());
        product.setStock(dto.getStock());
        product.setLockedStock(0);
        product.setStartTime(dto.getStartTime());
        product.setEndTime(dto.getEndTime());
        product.setStatus(dto.getStatus() == null ? 1 : dto.getStatus());

        productMapper.insert(product);

        Long productId = product.getId();

        //预热 Redis（实时）
        String key = "seckill:stock:" + productId;

        redisTemplate.opsForValue().set(
                key,
                String.valueOf(product.getStock())
        );

        return product;
    }

    @Override
    public List<ProductDTO> getProductList() {

        List<Product> products = productMapper.selectAllProducts();

        List<ProductDTO> result = new ArrayList<>();

        List<Long> productIds = products.stream()
                .map(Product::getId)
                .toList();

        if (productIds.isEmpty()) return Collections.emptyList();

        List<ProductImage> mainImages =
                productImageMapper.selectMainImagesByProductIds(productIds);

        Map<Long, String> imageMap = mainImages.stream()
                .collect(Collectors.toMap(
                        ProductImage::getProductId,
                        ProductImage::getImageUrl
                ));

        for (Product product : products) {

            ProductDTO dto = new ProductDTO();

            dto.setId(product.getId());
            dto.setName(product.getName());
            dto.setDescription(product.getDescription());
            dto.setPrice(product.getPrice());
            dto.setSeckillPrice(product.getSeckillPrice());
            dto.setStock(product.getStock());

            // 直接从Map拿
            dto.setMainImage(imageMap.get(product.getId()));

            result.add(dto);
        }

        return result;
    }
}
