package com.pgmanagement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pgmanagement.dto.RoomDetailsResponse;
import com.pgmanagement.dto.TenantAllocationRequest;
import com.pgmanagement.service.TenantAllocationService;
import com.pgmanagement.dto.TenantRoomHistoryResponse;

import java.util.List;
import com.pgmanagement.dto.OccupantResponse;

@RestController
@RequestMapping("/api/tenant-allocation")
@CrossOrigin(origins = "*")
public class TenantAllocationController {

    private final TenantAllocationService tenantAllocationService;

    public TenantAllocationController(TenantAllocationService tenantAllocationService) {
        this.tenantAllocationService = tenantAllocationService;
    }

    @PostMapping
    public ResponseEntity<String> allocateTenant(
            @RequestBody TenantAllocationRequest request) {

        tenantAllocationService.allocateTenant(request);

        return ResponseEntity.ok("Tenant allocated successfully.");
    }
    
    @PutMapping("/vacate/{tenantId}")
    public ResponseEntity<String> vacateTenant(
            @PathVariable Long tenantId) {

        tenantAllocationService.vacateTenant(tenantId);

        return ResponseEntity.ok(
                "Tenant vacated successfully.");
    }
    
    @GetMapping("/room-details/{pgId}/{roomNo}")
    public ResponseEntity<RoomDetailsResponse> getRoomDetails(
            @PathVariable Long pgId,
            @PathVariable String roomNo) {

        return ResponseEntity.ok(
                tenantAllocationService.getRoomDetails(
                        pgId,
                        roomNo));
    }
    
    @GetMapping("/occupants/{pgId}/{roomNo}")
    public ResponseEntity<List<OccupantResponse>> getOccupantsByRoom(
            @PathVariable Long pgId,
            @PathVariable String roomNo) {

        return ResponseEntity.ok(
                tenantAllocationService.getOccupantsByRoom(
                        pgId,
                        roomNo));
    }
    
    @GetMapping("/history/{tenantId}")
    public ResponseEntity<List<TenantRoomHistoryResponse>>
    getTenantRoomHistory(
            @PathVariable Long tenantId) {

        return ResponseEntity.ok(
                tenantAllocationService
                        .getTenantRoomHistory(
                                tenantId));
    }
}