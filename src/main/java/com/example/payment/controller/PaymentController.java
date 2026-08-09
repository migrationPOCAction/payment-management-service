package com.example.payment.controller;

import org.springframework.web.bind.annotation.*;
import com.example.payment.dto.PaymentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.payment.service.PaymentService;
import com.example.payment.exception.PaymentNotFoundException;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @GetMapping("/{id}")
    public PaymentDTO getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found"));
    }
}