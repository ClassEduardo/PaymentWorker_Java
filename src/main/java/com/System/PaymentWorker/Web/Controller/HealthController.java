package com.System.PaymentWorker.Web.Controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.System.PaymentWorker.Application.Service.HealthCheckService;

@RestController
public class HealthController {
    private final HealthCheckService healthCheckService;

    public HealthController(HealthCheckService healthCheckService){
        this.healthCheckService = healthCheckService;
    }

    @GetMapping("/health")
    public Map<String, Object> health(){
        return healthCheckService.checkHealth();
    }
}   
