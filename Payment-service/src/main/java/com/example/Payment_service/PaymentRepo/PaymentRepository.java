package com.example.Payment_service.PaymentRepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Payment_service.Entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
