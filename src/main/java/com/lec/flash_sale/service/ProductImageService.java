package com.lec.flash_sale.service;

import com.lec.flash_sale.entity.ProductImage;

import java.util.List;

public interface ProductImageService {

    List<ProductImage> getImagesByProductId(Long productId);

    ProductImage getMainImage(Long productId);

    void saveImages(Long productId, List<ProductImage> images);

    void deleteByProductId(Long productId);
}