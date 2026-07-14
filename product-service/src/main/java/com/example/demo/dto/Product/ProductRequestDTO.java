package com.example.demo.dto.Product;

import jakarta.persistence.Column;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Valid
public class ProductRequestDTO {
    @NotBlank(message = "Name must not be blank")
    private String name;

    @NotNull
    @Positive(message = "Price must larger 0")
    private Double price;

    @NotNull
    @PositiveOrZero(message = "Stock quantity must larger 0")
    private Integer stockQuantity;
}
