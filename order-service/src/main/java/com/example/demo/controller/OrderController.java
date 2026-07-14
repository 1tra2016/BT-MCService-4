package com.example.demo.controller;

import com.example.demo.dto.order.OrderCreateDTO;
import com.example.demo.dto.order.OrderResponseDTO;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.service.IOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor

public class OrderController {
    private final IOrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponseDTO>> create(
            @Valid @RequestBody OrderCreateDTO request
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                orderService.create(request),
                "Success"
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> getById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                200,
                orderService.getById(id),
                "Success"
        ));
    }
}