package com.example.Payment_service.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Payment_service.Entity.Payment;
import com.example.Payment_service.PaymentRepo.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository repo;

    public PaymentService(PaymentRepository repo) {
        this.repo = repo;
    }

    public Payment save(Payment payment) {
        return repo.save(payment);
    }

    public List<Payment> getAll() {
        return repo.findAll();
    }
}
