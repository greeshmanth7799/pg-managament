package com.pgmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pgmanagement.entity.Tenant;
import com.pgmanagement.service.TenantService;

@RestController
@RequestMapping("/api/tenants")
@CrossOrigin(origins = "*")
public class TenantController {

    @Autowired
    private TenantService tenantService;

    // Create Tenant
    @PostMapping
    public String createTenant(@RequestBody Tenant tenant) {
        Tenant x = tenantService.saveTenant(tenant);
        return "Tenant created successfully with tenant id " + x.getId();
    }

    // Get All Tenants
    @GetMapping
    public List<Tenant> getAllTenants() {
        return tenantService.getAllTenants();
    }

    // Get Tenant By Id
    @GetMapping("/{id}")
    public Tenant getTenantById(@PathVariable Long id) {
        return tenantService.getTenantById(id);
    }

    // Update Tenant
    @PutMapping("/{id}")
    public Tenant updateTenant(@PathVariable Long id,
                               @RequestBody Tenant tenant) {
        return tenantService.updateTenant(id, tenant);
    }

    // Delete Tenant
    @DeleteMapping("/{id}")
    public String deleteTenant(@PathVariable Long id) {
        tenantService.deleteTenant(id);
        return "Tenant deleted successfully";
    }
}