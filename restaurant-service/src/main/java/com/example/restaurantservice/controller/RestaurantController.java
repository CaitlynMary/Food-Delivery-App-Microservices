package com.example.restaurantservice.controller;

import com.example.restaurantservice.dto.MenuItemRequest;
import com.example.restaurantservice.dto.RestaurantRequest;
import com.example.restaurantservice.dto.RestaurantResponse;
import com.example.restaurantservice.entity.MenuItem;
import com.example.restaurantservice.service.IRestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;



    @RestController
    public class RestaurantController {

        @Autowired
        private IRestaurantService restaurantService;

        @PostMapping("/restaurant")
        public ResponseEntity<RestaurantResponse> createRestaurant(@RequestBody RestaurantRequest request) {
            RestaurantResponse response = restaurantService.createRestaurant(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }

        @GetMapping("/restaurant/{id}")
        public ResponseEntity<RestaurantResponse> getRestaurant(@PathVariable Long id) {
            RestaurantResponse response = restaurantService.getRestaurantById(id);
            return ResponseEntity.ok(response);
        }

        @PostMapping("/restaurant/{restaurantId}/menu")
        public ResponseEntity<MenuItem> addMenuItem(@PathVariable Long restaurantId,
                                                    @RequestBody MenuItemRequest request) {
            MenuItem item = restaurantService.addMenuItem(restaurantId, request);
            return new ResponseEntity<>(item, HttpStatus.CREATED);
        }

        @GetMapping("/restaurant/{restaurantId}/menu")
        public ResponseEntity<List<MenuItem>> getRestaurantMenu(@PathVariable Long restaurantId) {
            List<MenuItem> menu = restaurantService.getRestaurantMenu(restaurantId);
            return ResponseEntity.ok(menu);
        }
    }
