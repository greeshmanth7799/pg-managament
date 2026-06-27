package com.pgmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pgmanagement.entity.RentPayment;
import com.pgmanagement.entity.Tenant;

@Repository
public interface RentPaymentRepository
        extends JpaRepository<RentPayment, Long> {

    List<RentPayment> findByStatus(String status);

    List<RentPayment> findByMonthAndYear(
            Integer month,
            Integer year);

    boolean existsByTenantAndMonthAndYear(
            Tenant tenant,
            Integer month,
            Integer year);
}