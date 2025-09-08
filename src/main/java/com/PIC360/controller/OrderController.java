package com.PIC360.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @PostMapping
    public String submitOrder(@RequestBody OrderRequest orderRequest) {
        // For now, just print or log the order details and respond
        System.out.println("Received order: " + orderRequest);
        return "Order received!";
    }

    // You will need to create the OrderRequest class as a simple POJO matching your form data
}
