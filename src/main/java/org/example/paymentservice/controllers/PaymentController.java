package org.example.paymentservice.controllers;

import org.example.paymentservice.dtos.InitiatePaymentRequestDto;
import org.example.paymentservice.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public String initiatePayment(@RequestBody InitiatePaymentRequestDto requestDto) {
        return paymentService.initiatePayment(requestDto.getAmount(), requestDto.getOrderId(), requestDto.getPhoneNumber(), requestDto.getName(), requestDto.getEmail());
    }
}
