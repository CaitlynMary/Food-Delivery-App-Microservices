package com.example.orderservice.dto.external;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@AllArgsConstructor
@NoArgsConstructor
@Data

public class MenuItem {
    private Long id;
    private Long restaurantId;
    private String name;
    private BigDecimal price;
    private Boolean available;
}
