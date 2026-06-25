package com.api.insurance_management_platform.controller;
import com.api.insurance_management_platform.dto.Payment;
import com.api.insurance_management_platform.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    @Autowired
    private PaymentService service;
    @PostMapping("/save")
    public Payment savePayment(@RequestBody Payment payment) {

        return service.savePayment(payment);
    }
    @GetMapping("/all")
    public List<Payment> getAllPayment(){
        return service.getAllPayments();
    }
}

