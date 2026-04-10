package com.example.orderservice.client;//package com.example.orderservice.client;
//
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//
//public interface RestaurantServiceClient {
//    @FeignClient(name = "restaurant-service", url = "${external.restaurant-service.url}")
//    public interface RestaurantServiceClient {
//
//        @GetMapping("/api/restaurants/{id}")
//        RestaurantResponse getRestaurantById(@PathVariable Long id);
//    }
//}
import com.example.restaurantservice.dto.RestaurantResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "restaurant-service", url = "${external.restaurant-service.url}")
public interface RestaurantServiceClient {

    @GetMapping("/restaurant/{id}")
    RestaurantResponse getRestaurant(@PathVariable("id") Long id);
}