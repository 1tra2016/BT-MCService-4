package com.example.demo.service;

import com.example.demo.dto.order.OrderCreateDTO;
import com.example.demo.dto.order.OrderResponseDTO;
import org.springframework.stereotype.Service;

@Service
public interface IOrderService {

    OrderResponseDTO create(OrderCreateDTO request);

    OrderResponseDTO getById(Long id);
}