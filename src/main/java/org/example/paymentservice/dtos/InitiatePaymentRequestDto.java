package org.example.paymentservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InitiatePaymentRequestDto {
    private Long amount;
    private String orderId;
    private String phoneNumber;
    private String name;
    private String email;
}
