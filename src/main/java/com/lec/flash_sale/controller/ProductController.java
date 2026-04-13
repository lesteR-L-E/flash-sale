package com.lec.flash_sale.controller;

import com.lec.flash_sale.common.Result;
import com.lec.flash_sale.dto.ProductCreateDTO;
import com.lec.flash_sale.entity.Product;
import com.lec.flash_sale.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/create")
    public Product create(@RequestBody @Valid ProductCreateDTO dto) {
        return productService.createProduct(dto);
    }

    @GetMapping("/list")
    public Result getProductList() {
        return Result.success(productService.getProductList());
    }

}
