package com.pgmanagement.service;

import java.util.List;

import com.pgmanagement.dto.OccupantResponse;
import com.pgmanagement.dto.RoomDetailsResponse;
import com.pgmanagement.dto.TenantAllocationRequest;
import com.pgmanagement.dto.TenantRoomHistoryResponse;

public interface TenantAllocationService {

    void allocateTenant(TenantAllocationRequest request);

    void vacateTenant(Long tenantId);
    
    RoomDetailsResponse getRoomDetails(
            Long pgId,
            String roomNo);
    
    List<OccupantResponse> getOccupantsByRoom(
            Long pgId,
            String roomNo);
    
    List<TenantRoomHistoryResponse> getTenantRoomHistory(
            Long tenantId);
}