package com.pgmanagement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pgmanagement.dto.TenantAllocationRequest;
import com.pgmanagement.service.TenantAllocationService;

@RestController
@RequestMapping("/api/allocation")
@CrossOrigin("*")
public class TenantAllocationController {

    private final TenantAllocationService service;

    public TenantAllocationController(
            TenantAllocationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> allocate(
            @RequestBody TenantAllocationRequest request) {

        service.allocateTenant(request);

        return ResponseEntity.ok(
                "Tenant allocated successfully");
    }
}