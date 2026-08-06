package com.example.order;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @GetMapping
    public String getOrders() {
        return "Order service is working";
    }

    @PostMapping
    public String createOrder() {
        return "Order created successfully";
    }
}