package com.example.payment.controller;

import org.springframework.web.bind.annotation.*;
import com.example.payment.dto.PaymentDTO;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    @GetMapping
    public List<PaymentDTO> getAllPayments() {
        return new ArrayList<>(); // Placeholder for actual implementation
    }

    @PostMapping
    public void createPayment(@RequestBody PaymentDTO payment) {
        // Placeholder for creating a payment
    }
}