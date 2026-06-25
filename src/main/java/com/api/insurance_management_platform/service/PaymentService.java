package com.api.insurance_management_platform.service;

import com.api.insurance_management_platform.dao.PaymentDao;
import com.api.insurance_management_platform.dto.Payment;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PaymentService {

    private PaymentDao paymentDao;

    public Payment savePayment(Payment payment ){

        payment.setStatus("SUCCESS");
        return
                paymentDao.savePayment(payment);
    }

    public List<Payment> getAllPayments(){
        return
                paymentDao.getAllPayments();
    }
}
