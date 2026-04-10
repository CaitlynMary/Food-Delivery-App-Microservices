package com.example.restaurantservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import com.example.restaurantservice.entity.MenuItem;
import java.math.BigDecimal;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantResponse {

    private Long id;
    private String name;
    private String cuisine;
    private String address;
    private String phone;
    private BigDecimal rating;
    private Integer deliveryTime;
    private BigDecimal minOrder;
    private Boolean active;
    private List<MenuItem> menu;
}
