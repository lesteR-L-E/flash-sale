package com.lec.flash_sale.service;

import com.lec.flash_sale.dto.OrderDTO;
import com.lec.flash_sale.dto.ProductCreateDTO;
import com.lec.flash_sale.dto.ProductDTO;
import com.lec.flash_sale.entity.Product;

import java.util.List;

public interface ProductService {
    public Product createProduct(ProductCreateDTO dto);

    List<ProductDTO> getProductList();

}
