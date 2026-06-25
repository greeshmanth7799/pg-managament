package com.pgmanagement.service;

import java.util.List;

import com.pgmanagement.entity.Tenant;

public interface TenantService {

    Tenant saveTenant(Tenant tenant);

    List<Tenant> getAllTenants();

    Tenant getTenantById(Long id);

    Tenant updateTenant(Long id, Tenant tenant);

    void deleteTenant(Long id);
}