package com.lec.flash_sale.mapper;

import com.lec.flash_sale.entity.Orders;
import com.lec.flash_sale.entity.Product;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface OrderMapper {

    int countByUserAndProduct(@Param("userId") Long userId,
                              @Param("productId") Long productId);

    int insert(@Param("userId") Long userId,
               @Param("productName") String productName,
               @Param("productId") Long productId,
               @Param("quantity") Integer quantity,
               @Param("price") Double price,
               @Param("status") String status);

    List<Orders> selectBoughtProducts(@Param("userId") Long userId);

    int updateStatusToPaid(Long id);

    int updateStatusToRefunded(Long id);

    Orders selectById(Long productId);

}
