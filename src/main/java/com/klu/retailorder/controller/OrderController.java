package com.klu.retailorder.controller;

import com.klu.retailorder.dto.OrderRequestDto;
import com.klu.retailorder.model.Order;
import com.klu.retailorder.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order placeOrder(@RequestBody OrderRequestDto dto) {
        return orderService.placeOrder(dto);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
}
