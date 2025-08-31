package com.System.PaymentWorker.Application.Service.Worker;

import java.util.List;

import org.springframework.stereotype.Service;

import com.System.PaymentWorker.Application.Service.PaymentService;
import com.System.PaymentWorker.Domain.Model.Payment;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentWorkerService {
    private final PaymentService _service;

    public PaymentWorkerService(PaymentService paymentService) {
        this._service = paymentService;
    }

    //Executa a cada 5 min
    public void processPayment() {
        List<Payment> payments = _service.getAllPayments();
        
        if(!payments.isEmpty()) {
            log.info("🔄 Processando {} pagamentos", payments.size());
            payments.forEach(p -> log.info("✅ Pagamento processado: {}", p));
        } else {
            log.info("⏳ Nenhum pagamento para processar...");
        }
    }
}
