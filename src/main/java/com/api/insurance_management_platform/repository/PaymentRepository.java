package com.api.insurance_management_platform.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.api.insurance_management_platform.dto.Payment;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Integer>{
}
