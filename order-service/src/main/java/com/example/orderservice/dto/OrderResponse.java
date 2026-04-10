package com.example.orderservice.dto;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderResponse {

    private Long id;
    private Long userId;
    private String userName;
    private Long restaurantId;
    private List<OrderItemResponse> items;
    private BigDecimal subtotal;
    private BigDecimal total;
    private String deliveryAddress;
}
