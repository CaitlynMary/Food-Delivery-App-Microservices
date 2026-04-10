package com.example.orderservice.dto.external;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class RestuarantResponse {
    private Long id;
    private String name;
    private String cuisine;
    private Boolean active;
    private List<MenuItem> menu;
}
