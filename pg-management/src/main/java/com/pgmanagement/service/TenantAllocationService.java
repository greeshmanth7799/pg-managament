package com.pgmanagement.service;

import com.pgmanagement.dto.TenantAllocationRequest;

public interface TenantAllocationService {

    void allocateTenant(
            TenantAllocationRequest request);
}