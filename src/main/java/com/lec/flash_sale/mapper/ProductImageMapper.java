package com.lec.flash_sale.mapper;

import com.lec.flash_sale.entity.ProductImage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProductImageMapper {

    // 根据商品ID查所有图片（按排序）
    List<ProductImage> selectByProductId(@Param("productId") Long productId);

    // 查主图
    ProductImage selectMainImage(@Param("productId") Long productId);

    // 批量插入
    int insertBatch(@Param("images") List<ProductImage> images);

    // 删除某商品所有图片
    int deleteByProductId(@Param("productId") Long productId);

    //批量查询主图
    List<ProductImage> selectMainImagesByProductIds(@Param("productIds") List<Long> productIds);
}