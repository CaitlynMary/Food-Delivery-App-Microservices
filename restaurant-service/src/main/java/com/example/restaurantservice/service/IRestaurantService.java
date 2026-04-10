package com.example.restaurantservice.service;

import com.example.restaurantservice.dto.MenuItemRequest;
import com.example.restaurantservice.dto.RestaurantRequest;
import com.example.restaurantservice.dto.RestaurantResponse;

import com.example.restaurantservice.entity.MenuItem;
import java.util.List;

public interface IRestaurantService   {
    RestaurantResponse createRestaurant(RestaurantRequest request);

    RestaurantResponse getRestaurantById(Long id);

    List<RestaurantResponse> getAllRestaurants();

    MenuItem addMenuItem(Long restaurantId, MenuItemRequest request);

    List<MenuItem> getRestaurantMenu(Long restaurantId);
}
