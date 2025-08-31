package com.System.PaymentWorker.Application.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.System.PaymentWorker.Domain.DTO.PaymentRequest;
import com.System.PaymentWorker.Domain.DTO.PaymentSummaryResponse;
import com.System.PaymentWorker.Domain.Model.Payment;

@Service
public class PaymentService {
    private final List<Payment> payments = new ArrayList<>();
    private Long nextId = 1L;

    public Payment addPayment(PaymentRequest request) {
        Payment payment = new Payment(nextId++, request.getCustomerId(), request.getAmount(), LocalDateTime.now());

        payments.add(payment);
        return payment;
    } 

    public List<Payment> getAllPayments() {
        return payments;
    }

    public PaymentSummaryResponse getSummary(String customerId) {
        double total = payments.stream()
                .filter(p -> p.getCustomerId().equals(customerId))
                .mapToDouble(Payment::getAmount)
                .sum();

        return new PaymentSummaryResponse(customerId, total);
    }

    public List<Payment> getPaymentsByDate(LocalDate from, LocalDate to) {
        return payments.stream()
                       .filter(p -> {
                            LocalDate date = p.getCreateAt().toLocalDate();
                            return (date.isEqual(from) || date.isAfter(from)) &&
                                   (date.isEqual(to) || date.isBefore(to));
                       })
                       .toList();
    }
}   
