package com.pgmanagement.service;

import java.util.List;

import com.pgmanagement.dto.GenerateRentRequest;
import com.pgmanagement.dto.RentPaymentRequest;
import com.pgmanagement.entity.RentPayment;

public interface RentPaymentService {

    // Generate monthly rent for all active tenants
    void generateMonthlyRent(GenerateRentRequest request);

    // Record rent payment
    RentPayment recordPayment(Long rentPaymentId,
                              RentPaymentRequest request);

    // View all pending rents
    List<RentPayment> getPendingRent();

    // View all rent records
    List<RentPayment> getAllRentPayments();

    // View rent payment by ID
    RentPayment getRentPaymentById(Long id);
}