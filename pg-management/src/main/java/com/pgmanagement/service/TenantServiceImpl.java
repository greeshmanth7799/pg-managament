package com.pgmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pgmanagement.entity.Tenant;
import com.pgmanagement.repository.TenantRepository;
import com.pgmanagement.service.TenantService;

@Service
public class TenantServiceImpl implements TenantService {

    @Autowired
    private TenantRepository tenantRepository;

    @Override
    public Tenant saveTenant(Tenant tenant) {
        return tenantRepository.save(tenant);
    }

    @Override
    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }

    @Override
    public Tenant getTenantById(Long id) {
        return tenantRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Tenant not found"));
    }

    @Override
    public Tenant updateTenant(Long id, Tenant tenant) {

        Tenant existing = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Tenant not found"));

        existing.setName(tenant.getName());
        existing.setPhone(tenant.getPhone());
        existing.setAadharNo(tenant.getAadharNo());
        existing.setAddress(tenant.getAddress());
        existing.setOccupation(tenant.getOccupation());
        existing.setJoiningDate(tenant.getJoiningDate());
        existing.setRentAmount(tenant.getRentAmount());
        existing.setAdvanceAmount(tenant.getAdvanceAmount());
        existing.setStatus(tenant.getStatus());

        return tenantRepository.save(existing);
    }

    @Override
    public void deleteTenant(Long id) {
        tenantRepository.deleteById(id);
    }
}