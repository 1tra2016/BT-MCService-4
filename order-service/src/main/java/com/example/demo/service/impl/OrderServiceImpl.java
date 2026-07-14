package com.example.demo.service.impl;

import com.example.demo.dto.order.OrderCreateDTO;
import com.example.demo.dto.order.OrderResponseDTO;
import com.example.demo.entity.Order;
import com.example.demo.exception.exceptions.ResourceNotFoundException;
import com.example.demo.mapper.OrderMapper;
import com.example.demo.repository.OrderRepository;
import com.example.demo.service.IOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements IOrderService {

    Double productPrice = 100.0;
    private final OrderRepository repository;

    @Override
    public OrderResponseDTO create(OrderCreateDTO dto) {

        Double totalAmount = productPrice * dto.getQuantity();

        Order order = OrderMapper.toEntity(dto);
        order.setTotalAmount(totalAmount);

        Order saved = repository.save(order);

        return OrderMapper.toResponse(saved);
    }

    @Override
    public OrderResponseDTO getById(Long id) {

        Order order = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        return OrderMapper.toResponse(order);
    }
}
