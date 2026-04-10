package com.example.orderservice.service;

import com.example.orderservice.dto.OrderRequest;
import com.example.orderservice.dto.OrderResponse;
import jakarta.validation.Valid;

public interface OrderService {
    OrderResponse createOrder(@Valid OrderRequest request);
}
