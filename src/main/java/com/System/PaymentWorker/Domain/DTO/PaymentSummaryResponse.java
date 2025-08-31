package com.System.PaymentWorker.Domain.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentSummaryResponse {
    private String customerId;
    private Double totalAmount;
}
