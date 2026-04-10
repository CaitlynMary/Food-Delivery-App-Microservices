package com.example.restaurantservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantRequest {

    private String name;


    private String cuisine;


    private String address;


    private String phone;


    private BigDecimal rating;

    private Integer deliveryTime;

    private BigDecimal minOrder;
}
