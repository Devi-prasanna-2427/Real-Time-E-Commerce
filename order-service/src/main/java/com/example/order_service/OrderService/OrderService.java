package com.example.order_service.OrderService;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.order_service.Entity.orders;
import com.example.order_service.OrderRepository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public orders save(orders order) {
        return repo.save(order);
    }
    
    public orders update(Long id, orders order) {
        orders existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        existing.setUserId(order.getUserId());
        existing.setProductId(order.getProductId());
        existing.setQuantity(order.getQuantity());

        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<orders> getAll() {
        return repo.findAll();
    }
}