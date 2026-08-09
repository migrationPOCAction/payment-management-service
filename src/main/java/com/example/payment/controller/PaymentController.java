package com.example.payment.controller;

import org.springframework.web.bind.annotation.*;
import com.example.payment.dto.PaymentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.payment.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @GetMapping
    public List<PaymentDTO> getAllPayments() {
        return paymentService.getAllPayments(); // Updated with service call
    }

    @PostMapping
    public void createPayment(@RequestBody PaymentDTO payment) {
        paymentService.createPayment(payment); // Updated with service call
    }
}