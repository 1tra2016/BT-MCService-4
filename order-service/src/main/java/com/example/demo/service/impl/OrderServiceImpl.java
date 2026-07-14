package com.example.demo.service.impl;

import com.example.demo.dto.order.OrderCreateDTO;
import com.example.demo.dto.order.OrderResponseDTO;
import com.example.demo.dto.product.ProductDTO;
import com.example.demo.entity.Order;
import com.example.demo.exception.exceptions.ResourceNotFoundException;
import com.example.demo.mapper.OrderMapper;
import com.example.demo.repository.OrderRepository;
import com.example.demo.service.IOrderService;
import com.example.demo.service.ProductClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements IOrderService {

    private final OrderRepository repository;
    private final ProductClient productClient;

    @Override
    public OrderResponseDTO create(OrderCreateDTO dto) {
        Long id = dto.getProductId();

        ProductDTO product =
                productClient.getProduct(id);

        System.out.println(product.getPrice());
        System.out.println(dto.getQuantity());

        Double totalAmount = product.getPrice() * dto.getQuantity();

        System.out.println(totalAmount);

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
