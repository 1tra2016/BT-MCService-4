package com.example.demo.service;

import com.example.demo.dto.Product.ProductRequestDTO;
import com.example.demo.dto.Product.ProductResponseDTO;

import java.util.List;

public interface IProductService {
    ProductResponseDTO getProduct(Long id);
    ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO);
    List<ProductResponseDTO>  getProducts();
}