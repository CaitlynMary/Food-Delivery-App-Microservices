package com.example.orderservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderItemRequest {

    private Long itemId;          // ✅ keep this
    private String itemName;
    private Integer quantity;
    private BigDecimal price;
}