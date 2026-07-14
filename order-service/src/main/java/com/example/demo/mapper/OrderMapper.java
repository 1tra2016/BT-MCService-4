package com.example.demo.mapper;

import com.example.demo.dto.order.OrderCreateDTO;
import com.example.demo.dto.order.OrderResponseDTO;
import com.example.demo.entity.Order;

import java.time.LocalDateTime;

public class OrderMapper {

    public static Order toEntity(OrderCreateDTO dto) {
        Order order = new Order();
        order.setCustomerId(dto.getCustomerId());
        order.setProductId(dto.getProductId());

        // Tự gán thời gian tạo đơn
        order.setOrderDate(LocalDateTime.now());

        return order;
    }

    public static OrderResponseDTO toResponse(Order entity) {
        return new OrderResponseDTO(
                entity.getId(),
                entity.getCustomerId(),
                entity.getProductId(),
                entity.getOrderDate(),
                entity.getTotalAmount()
        );
    }
}