package com.example.orderservice.dto;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;



@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderRequest {

    private Long userId;

    private Long restaurantId;

    private List<OrderItemRequest> items;

    private String deliveryAddress;
}
