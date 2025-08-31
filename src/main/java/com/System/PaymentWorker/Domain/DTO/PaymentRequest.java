package com.System.PaymentWorker.Domain.DTO;

import lombok.Data;

@Data
public class PaymentRequest {
    private String customerId;
    private Double amount;
}
