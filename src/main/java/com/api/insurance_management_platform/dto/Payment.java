package com.api.insurance_management_platform.dto;

import jakarta.persistence.*;
import org.hibernate.annotations.ManyToAny;
@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int paymentId;

    private double amount;

    private String paymentDate;

    private String status;
    @ManyToOne
    private Client client;

    @ManyToOne
    private InsurancePolicy insurancePolicy;
    public void setStatus(String success) {
    }
}
