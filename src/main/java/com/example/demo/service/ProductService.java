package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.dto.ProductDto;

public interface ProductService {
    List<ProductDto> getAllProducts();
    Optional<ProductDto> getProductById(Long id);
    ProductDto createProduct(ProductDto productDto);
    Optional<ProductDto> updateProduct(Long id, ProductDto productDto);
    boolean deleteProduct(Long id);
}