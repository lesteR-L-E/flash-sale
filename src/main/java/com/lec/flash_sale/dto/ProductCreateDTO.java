package com.lec.flash_sale.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductCreateDTO {

    @NotBlank(message = "商品名不能为空")
    private String name;

    private String description;

    @NotNull(message = "原价不能为空")
    @DecimalMin(value = "0.01", message = "原价必须大于0")
    private BigDecimal price;

    @DecimalMin(value = "0.00", message = "秒杀价不能为负")
    private BigDecimal seckillPrice;

    @NotNull(message = "库存不能为空")
    @Min(value = 0, message = "库存不能小于0")
    private Integer stock;

    // ❗ 注意：创建时不允许前端传 lockedStock
    // private Integer lockedStock;

    @NotNull(message = "开始时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @Min(0)
    @Max(1)
    private Integer status;
}
