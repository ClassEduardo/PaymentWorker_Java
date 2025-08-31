package com.System.PaymentWorker.Web.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.System.PaymentWorker.Application.Service.PaymentService;
import com.System.PaymentWorker.Domain.DTO.PaymentRequest;
import com.System.PaymentWorker.Domain.DTO.PaymentSummaryResponse;
import com.System.PaymentWorker.Domain.Model.Payment;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService _service) {
        this.paymentService = _service;
    }

    @PostMapping
    public Payment createPayment(@RequestBody PaymentRequest request) {
        return paymentService.addPayment(request);
    }

    @GetMapping
    public List<Payment> listPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/summary/{customerId}")
    public PaymentSummaryResponse getSummary(@PathVariable String customerId){
        return paymentService.getSummary(customerId);
    }

    @GetMapping("/by-date")
    public List<Payment> getPaymentsByDate( 
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to){
                return paymentService.getPaymentsByDate(from, to);
            }
}
