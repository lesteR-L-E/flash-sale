package com.lec.flash_sale.mapper;

import com.lec.flash_sale.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;


@Mapper
public interface ProductMapper {

    int decreaseStock(@Param("productId") Long productId);

    List<Product> selectAllProducts();

    int insert(Product product);

    Product selectById(Long productId);

    Double selectPriceById(Long productId);

    void addStock(BigDecimal productId, Integer quantity);
}
