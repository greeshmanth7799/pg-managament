package com.pgmanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pgmanagement.dto.GenerateRentRequest;
import com.pgmanagement.dto.RentPaymentRequest;
import com.pgmanagement.entity.RentPayment;
import com.pgmanagement.service.RentPaymentService;

@RestController
@RequestMapping("/api/rent-payment")
@CrossOrigin("*")
public class RentPaymentController {

    private final RentPaymentService rentPaymentService;

    public RentPaymentController(
            RentPaymentService rentPaymentService) {

        this.rentPaymentService = rentPaymentService;
    }

    // 1. Generate Monthly Rent
    @PostMapping("/generate")
    public ResponseEntity<String> generateMonthlyRent(
            @RequestBody GenerateRentRequest request) {

        rentPaymentService.generateMonthlyRent(request);

        return ResponseEntity.ok(
                "Monthly rent generated successfully");
    }

    // 2. Record Rent Payment
    @PutMapping("/pay/{id}")
    public ResponseEntity<RentPayment> recordPayment(
            @PathVariable Long id,
            @RequestBody RentPaymentRequest request) {

        return ResponseEntity.ok(
                rentPaymentService.recordPayment(id, request));
    }

    // 3. View Pending Rent
    @GetMapping("/pending")
    public ResponseEntity<List<RentPayment>> getPendingRent() {

        return ResponseEntity.ok(
                rentPaymentService.getPendingRent());
    }

    // 4. View All Rent Payments
    @GetMapping
    public ResponseEntity<List<RentPayment>> getAllRentPayments() {

        return ResponseEntity.ok(
                rentPaymentService.getAllRentPayments());
    }

    // 5. View Rent Payment By ID
    @GetMapping("/{id}")
    public ResponseEntity<RentPayment> getRentPaymentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                rentPaymentService.getRentPaymentById(id));
    }
}