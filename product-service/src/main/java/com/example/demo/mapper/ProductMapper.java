package com.example.demo.mapper;


import com.example.demo.dto.Product.ProductRequestDTO;
import com.example.demo.dto.Product.ProductResponseDTO;
import com.example.demo.entity.Product;

public class ProductMapper {

    public static ProductResponseDTO toResponse(Product entity){

        return new ProductResponseDTO(
                entity.getId(),
                entity.getName(),
                entity.getPrice(),
                entity.getStockQuantity()
        );
    }
    public static Product toEntity(ProductRequestDTO dto){
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());
        return product;
    }

}