package com.api.insurance_management_platform.dao;

import com.api.insurance_management_platform.dto.Payment;
import com.api.insurance_management_platform.repository.PaymentRepository;

import java.util.List;

public class PaymentDao {

    private PaymentRepository repository;

    public Payment savePayment(Payment payment) {

        return repository.save(payment);
    }
    public List<Payment> getAllPayments(){
        return repository.findAll();

    }
}
