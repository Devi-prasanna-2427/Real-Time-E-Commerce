package com.example.order_service.OrderController;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.order_service.Entity.orders;
import com.example.order_service.OrderService.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public orders create(@RequestBody orders order) {
        return service.save(order);
    }

    @GetMapping
    public List<orders> getAll() {
        return service.getAll();
    }
}
