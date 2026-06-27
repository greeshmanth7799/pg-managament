package com.pgmanagement.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.pgmanagement.dto.GenerateRentRequest;
import com.pgmanagement.dto.RentPaymentRequest;
import com.pgmanagement.entity.RentPayment;
import com.pgmanagement.entity.Tenant;
import com.pgmanagement.entity.TenantRoomMapping;
import com.pgmanagement.repository.RentPaymentRepository;
import com.pgmanagement.repository.TenantRoomMappingRepository;

@Service
public class RentPaymentServiceImpl implements RentPaymentService {

    private final RentPaymentRepository rentPaymentRepository;
    private final TenantRoomMappingRepository mappingRepository;

    public RentPaymentServiceImpl(
            RentPaymentRepository rentPaymentRepository,
            TenantRoomMappingRepository mappingRepository) {

        this.rentPaymentRepository = rentPaymentRepository;
        this.mappingRepository = mappingRepository;
    }

    @Override
    public void generateMonthlyRent(
            GenerateRentRequest request) {

        List<TenantRoomMapping> activeMappings =
                mappingRepository.findByStatus("ACTIVE");

        for (TenantRoomMapping mapping : activeMappings) {

            Tenant tenant = mapping.getTenant();

            boolean alreadyGenerated =
                    rentPaymentRepository
                            .existsByTenantAndMonthAndYear(
                                    tenant,
                                    request.getMonth(),
                                    request.getYear());

            if (alreadyGenerated) {
                continue;
            }

            RentPayment rent = new RentPayment();

            rent.setTenant(tenant);
            rent.setPg(mapping.getPg());
            rent.setRoom(mapping.getRoom());
            rent.setBed(mapping.getBed());

            rent.setMonth(request.getMonth());
            rent.setYear(request.getYear());

            rent.setRentAmount(
                    tenant.getRentAmount());

            rent.setPaidAmount(0.0);

            rent.setDueAmount(
                    tenant.getRentAmount());

            rent.setStatus("PENDING");

            rentPaymentRepository.save(rent);
        }
    }

    @Override
    public RentPayment recordPayment(
            Long rentPaymentId,
            RentPaymentRequest request) {

        RentPayment rentPayment = rentPaymentRepository
                .findById(rentPaymentId)
                .orElseThrow(() ->
                        new RuntimeException("Rent record not found"));

        rentPayment.setPaidAmount(request.getPaidAmount());

        rentPayment.setPaymentMode(request.getPaymentMode());

        rentPayment.setPaymentDate(LocalDate.now());

        double due =
                rentPayment.getRentAmount()
                - request.getPaidAmount();

        rentPayment.setDueAmount(due);

        if (due <= 0) {

            rentPayment.setStatus("PAID");

        } else {

            rentPayment.setStatus("PARTIAL");
        }

        return rentPaymentRepository.save(rentPayment);
    }

    @Override
    public List<RentPayment> getPendingRent() {

        List<RentPayment> pending =
                rentPaymentRepository.findByStatus("PENDING");

        List<RentPayment> partial =
                rentPaymentRepository.findByStatus("PARTIAL");

        pending.addAll(partial);

        return pending;
    }

    @Override
    public List<RentPayment> getAllRentPayments() {

        return rentPaymentRepository.findAll();
    }

    @Override
    public RentPayment getRentPaymentById(Long id) {

        return rentPaymentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Rent Payment not found"));
    }
}