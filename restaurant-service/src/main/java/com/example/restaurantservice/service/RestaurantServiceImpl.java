package com.example.restaurantservice.service;

import com.example.restaurantservice.dto.MenuItemRequest;
import com.example.restaurantservice.dto.RestaurantRequest;
import com.example.restaurantservice.dto.RestaurantResponse;
import com.example.restaurantservice.entity.Restaurant;
import com.example.restaurantservice.repository.IRestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.restaurantservice.entity.MenuItem;
import java.util.List;




@Service
public class RestaurantServiceImpl implements IRestaurantService {

    @Autowired
    private IRestaurantRepository restaurantRepository;

    @Autowired
    private IMenuItemRepository menuItemRepository;

    @Override
    public RestaurantResponse createRestaurant(RestaurantRequest request) {
        Restaurant restaurant = new Restaurant();
        restaurant.setName(request.getName());
        restaurant.setAddress(request.getAddress());
        restaurant.setPhone(request.getPhone());
        restaurant.setRating(request.getRating());
        restaurant.setDeliveryTime(request.getDeliveryTime());
        restaurant.setMinOrder(request.getMinOrder());

        Restaurant saved = restaurantRepository.save(restaurant);

        return mapToResponse(saved);
    }

    @Override
    public RestaurantResponse getRestaurantById(Long id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        RestaurantResponse response = mapToResponse(restaurant);
        response.setMenu(menuItemRepository.findByRestaurantId(id));

        return response;
    }

    @Override
    public List<RestaurantResponse> getAllRestaurants() {
        return List.of();
    }

    @Override
    public MenuItem addMenuItem(Long restaurantId, MenuItemRequest request) {

        restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        MenuItem item = new MenuItem();
        item.setRestaurantId(restaurantId);
        item.setName(request.getName());
        item.setDescription(request.getDescription());
        item.setPrice(request.getPrice());
        item.setVegetarian(request.getVegetarian());

        return menuItemRepository.save(item);
    }

    @Override
    public List<MenuItem> getRestaurantMenu(Long restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    private RestaurantResponse mapToResponse(Restaurant restaurant) {
        RestaurantResponse response = new RestaurantResponse();
        response.setId(restaurant.getId());
        response.setName(restaurant.getName());
        response.setAddress(restaurant.getAddress());
        response.setPhone(restaurant.getPhone());
        response.setRating(restaurant.getRating());
        response.setDeliveryTime(restaurant.getDeliveryTime());
        response.setMinOrder(restaurant.getMinOrder());
        return response;
    }
}

