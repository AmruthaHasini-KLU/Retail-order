package com.klu.retailorder.service;

import com.klu.retailorder.repository.OrderItemRepository;
import com.klu.retailorder.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public ReportService(OrderRepository orderRepository,
                         OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    public double getTotalSales() {
        return orderRepository.findAll()
                .stream()
                .mapToDouble(order -> order.getTotalAmount())
                .sum();
    }
}
