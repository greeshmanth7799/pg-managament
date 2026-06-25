package com.pgmanagement.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.pgmanagement.dto.TenantAllocationRequest;
import com.pgmanagement.entity.*;
import com.pgmanagement.repository.*;
import com.pgmanagement.service.TenantAllocationService;

@Service
public class TenantAllocationServiceImpl
        implements TenantAllocationService {

    private final TenantRepository tenantRepository;
    private final PgMasterRepository pgRepository;
    private final RoomRepository roomRepository;
    private final BedRepository bedRepository;
    private final TenantRoomMappingRepository mappingRepository;

    public TenantAllocationServiceImpl(
            TenantRepository tenantRepository,
            PgMasterRepository pgRepository,
            RoomRepository roomRepository,
            BedRepository bedRepository,
            TenantRoomMappingRepository mappingRepository) {

        this.tenantRepository = tenantRepository;
        this.pgRepository = pgRepository;
        this.roomRepository = roomRepository;
        this.bedRepository = bedRepository;
        this.mappingRepository = mappingRepository;
    }

    @Override
    public void allocateTenant(
            TenantAllocationRequest request) {

        Tenant tenant =
                tenantRepository.findById(
                        request.getTenantId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Tenant not found"));

        PgMaster pg =
                pgRepository.findById(
                        request.getPgId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "PG not found"));

        Room room =
                roomRepository
                        .findByRoomNoAndPgId(
                                request.getRoomNo(),
                                request.getPgId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Room not found"));

        Bed bed =
                bedRepository
                        .findByBedNoAndPgId(
                                request.getBedNo(),
                                request.getPgId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Bed not found"));

        if ("OCCUPIED".equalsIgnoreCase(
                bed.getStatus())) {

            throw new RuntimeException(
                    "Bed already occupied");
        }

        TenantRoomMapping mapping =
                new TenantRoomMapping();

        mapping.setTenant(tenant);
        mapping.setRoom(room);
        mapping.setBed(bed);
        mapping.setStartDate(LocalDate.now());
        mapping.setStatus("ACTIVE");
        mapping.setPg(pg);

        mappingRepository.save(mapping);

        bed.setStatus("OCCUPIED");

        room.setOccupiedBeds(
                room.getOccupiedBeds() + 1);

        if (room.getOccupiedBeds()
                .equals(room.getTotalBeds())) {

            room.setStatus("FULL");

        } else {

            room.setStatus("PARTIAL");
        }

        bedRepository.save(bed);
        roomRepository.save(room);
    }
}