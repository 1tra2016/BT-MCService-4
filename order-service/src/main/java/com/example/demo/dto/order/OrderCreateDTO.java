package com.example.demo.dto.order;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderCreateDTO {
    @NotNull(message = "Customer id is required")
    private Long customerId;

    @NotNull(message = "Product id is required")
    private Long productId;

    @NotNull
    @Positive(message = "Quantity must be greater than 0")
    private Integer quantity;
}