package com.example.demo.controller;

import com.example.demo.dto.Product.ProductRequestDTO;
import com.example.demo.dto.Product.ProductResponseDTO;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.service.IProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final IProductService service;

    public ProductController(IProductService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> getProduct(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                service.getProduct(id)
        ));
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getProducts() {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                service.getProducts()
        ));
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<ProductResponseDTO>> createProduct(
            @Valid @RequestBody ProductRequestDTO productRequestDTO
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                service.createProduct(productRequestDTO)
        ));
    }

}