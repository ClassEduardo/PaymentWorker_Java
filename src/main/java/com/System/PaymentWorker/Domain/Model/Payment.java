package com.System.PaymentWorker.Domain.Model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Payment {
    private Long Id;
    private String customerId; 
    private Double amount;
    private LocalDateTime createAt;
}
