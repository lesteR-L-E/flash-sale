package com.lec.flash_sale.service.impl;

import com.lec.flash_sale.entity.ProductImage;
import com.lec.flash_sale.mapper.ProductImageMapper;
import com.lec.flash_sale.service.ProductImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductImageServiceImpl implements ProductImageService {

    @Autowired
    private ProductImageMapper productImageMapper;

    @Override
    public List<ProductImage> getImagesByProductId(Long productId) {
        return productImageMapper.selectByProductId(productId);
    }

    @Override
    public ProductImage getMainImage(Long productId) {
        return productImageMapper.selectMainImage(productId);
    }

    @Override
    public void saveImages(Long productId, List<ProductImage> images) {

        // 先删再插（简单粗暴，但稳定）
        productImageMapper.deleteByProductId(productId);

        for (ProductImage img : images) {
            img.setProductId(productId);
        }

        productImageMapper.insertBatch(images);
    }

    @Override
    public void deleteByProductId(Long productId) {
        productImageMapper.deleteByProductId(productId);
    }
}