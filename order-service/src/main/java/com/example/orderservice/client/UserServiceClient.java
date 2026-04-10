package com.example.orderservice.client;//package com.example.orderservice.client;
//
//import com.example.orderservice.dto.external.UserResponse;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//
//public interface UserServiceClient {
//    @FeignClient(name = "user-service", url = "${external.user-service.url}")
//    public interface UserServiceClient {
//
//        @GetMapping("/api/users/{id}")
//        UserResponse getUserById(@PathVariable Long id);
//    }
//}
//package com.example.orderservice.client;
//
//import com.example.orderservice.dto.external.UserResponse;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.*;
//
//@FeignClient(name = "user-service", url = "${external.user-service.url}")
//public interface UserServiceClient {
//
//    @GetMapping("/api/users/{id}")
//    UserResponse getUserById(@PathVariable Long id);
//
//}



import com.example.orderservice.dto.external.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service", url = "${external.user-service.url}")
public interface UserServiceClient {

    @GetMapping("/users/{id}")
    UserResponse getUser(@PathVariable("id") Long id);
}