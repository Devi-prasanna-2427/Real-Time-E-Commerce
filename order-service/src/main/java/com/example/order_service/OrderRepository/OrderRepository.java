package com.example.order_service.OrderRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.order_service.Entity.orders;

public interface OrderRepository extends JpaRepository<orders, Long> {

}
