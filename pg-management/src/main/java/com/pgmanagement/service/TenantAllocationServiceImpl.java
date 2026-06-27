package com.pgmanagement.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pgmanagement.dto.BedDetailsResponse;
import com.pgmanagement.dto.OccupantResponse;
import com.pgmanagement.dto.RoomDetailsResponse;
import com.pgmanagement.dto.TenantAllocationRequest;
import com.pgmanagement.dto.TenantRoomHistoryResponse;
import com.pgmanagement.entity.Bed;
import com.pgmanagement.entity.PgMaster;
import com.pgmanagement.entity.Room;
import com.pgmanagement.entity.Tenant;
import com.pgmanagement.entity.TenantRoomMapping;
import com.pgmanagement.repository.BedRepository;
import com.pgmanagement.repository.PgMasterRepository;
import com.pgmanagement.repository.RoomRepository;
import com.pgmanagement.repository.TenantRepository;
import com.pgmanagement.repository.TenantRoomMappingRepository;

@Service
public class TenantAllocationServiceImpl
        implements TenantAllocationService {

    private final TenantRepository tenantRepository;
    private final PgMasterRepository pgRepository;
    private final RoomRepository roomRepository;
    private final BedRepository bedRepository;
    private final TenantRoomMappingRepository mappingRepository;
    private final BedService bedService;

    public TenantAllocationServiceImpl(
            TenantRepository tenantRepository,
            PgMasterRepository pgRepository,
            RoomRepository roomRepository,
            BedRepository bedRepository,
            TenantRoomMappingRepository mappingRepository,
            BedService bedService) {

        this.tenantRepository = tenantRepository;
        this.pgRepository = pgRepository;
        this.roomRepository = roomRepository;
        this.bedRepository = bedRepository;
        this.mappingRepository = mappingRepository;
        this.bedService = bedService;
    }

    @Override
    @Transactional
    public void allocateTenant(TenantAllocationRequest request) {

        // Fetch Tenant
        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() ->
                        new RuntimeException("Tenant not found"));

        // Prevent duplicate allocation
        if (mappingRepository.existsByTenantAndStatus(tenant, "ACTIVE")) {
            throw new RuntimeException("Tenant is already allocated.");
        }

        // Fetch PG
        PgMaster pg = pgRepository.findById(request.getPgId())
                .orElseThrow(() ->
                        new RuntimeException("PG not found"));

        // Fetch Room
        Room room = roomRepository
                .findByRoomNoAndPgId(request.getRoomNo(), request.getPgId())
                .orElseThrow(() ->
                        new RuntimeException("Room not found"));

        // Fetch Bed
        Bed bed = bedRepository
                .findByBedNoAndPgId(request.getBedNo(), request.getPgId())
                .orElseThrow(() ->
                        new RuntimeException("Bed not found"));

        // Validate Bed belongs to selected Room
        if (!bed.getRoom().getId().equals(room.getId())) {
            throw new RuntimeException("Selected bed does not belong to the selected room.");
        }

        // Check Bed Status
        if ("OCCUPIED".equalsIgnoreCase(bed.getStatus())) {
            throw new RuntimeException("Bed is already occupied.");
        }

        // Create Mapping
        TenantRoomMapping mapping = new TenantRoomMapping();

        mapping.setTenant(tenant);
        mapping.setPg(pg);
        mapping.setRoom(room);
        mapping.setBed(bed);
        mapping.setStartDate(LocalDate.now());
        mapping.setStatus("ACTIVE");

        mappingRepository.save(mapping);

        // Update Bed Status
        bed.setStatus("OCCUPIED");
        bedRepository.save(bed);

        // Automatically update Room Occupancy
        bedService.updateRoomOccupancyCounters(room);
    }

    @Override
    @Transactional
    public void vacateTenant(Long tenantId) {

        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() ->
                        new RuntimeException("Tenant not found"));

        TenantRoomMapping mapping =
                mappingRepository.findByTenantAndStatus(
                        tenant,
                        "ACTIVE")
                .orElseThrow(() ->
                        new RuntimeException("Tenant is not allocated."));

        Bed bed = mapping.getBed();

        Room room = mapping.getRoom();

        // Update Mapping
        mapping.setStatus("VACATED");
        
        mapping.setEndDate(LocalDate.now());

        mappingRepository.save(mapping);

        // Free Bed
        bed.setStatus("VACANT");

        bedRepository.save(bed);

        // Update Room Occupancy
        bedService.updateRoomOccupancyCounters(room);

    }

    @Override
    public RoomDetailsResponse getRoomDetails(
            Long pgId,
            String roomNo) {

        Room room = roomRepository
                .findByRoomNoAndPgId(roomNo, pgId)
                .orElseThrow(() ->
                        new RuntimeException("Room not found"));

        RoomDetailsResponse response =
                new RoomDetailsResponse();

        response.setPgName(room.getPg().getPgName());
        response.setRoomNo(room.getRoomNo());
        response.setSharingType(room.getSharingType());
        response.setBalconyType(room.getBalconyType());
        response.setTotalBeds(room.getTotalBeds());
        response.setOccupiedBeds(room.getOccupiedBeds());
        response.setStatus(room.getStatus());

        List<BedDetailsResponse> bedResponses =
                new ArrayList<>();

        List<Bed> beds =
                bedRepository.findByRoomId(room.getId());

        for (Bed bed : beds) {

            BedDetailsResponse bedResponse =
                    new BedDetailsResponse();

            bedResponse.setBedNo(bed.getBedNo());
            bedResponse.setStatus(bed.getStatus());

            mappingRepository
                    .findByBedAndStatus(bed, "ACTIVE")
                    .ifPresent(mapping ->
                            bedResponse.setTenantName(
                                    mapping.getTenant().getName()));

            bedResponses.add(bedResponse);
        }

        response.setBeds(bedResponses);

        return response;
    }

    @Override
    public List<OccupantResponse> getOccupantsByRoom(
            Long pgId,
            String roomNo) {

        Room room = roomRepository
                .findByRoomNoAndPgId(roomNo, pgId)
                .orElseThrow(() ->
                        new RuntimeException("Room not found"));

        List<TenantRoomMapping> mappings =
                mappingRepository.findByRoomAndStatus(
                        room,
                        "ACTIVE");

        List<OccupantResponse> occupants =
                new ArrayList<>();

        for (TenantRoomMapping mapping : mappings) {

            OccupantResponse response =
                    new OccupantResponse();

            response.setTenantId(
                    mapping.getTenant().getId());

            response.setTenantName(
                    mapping.getTenant().getName());

            response.setBedNo(
                    mapping.getBed().getBedNo());

            occupants.add(response);
        }

        return occupants;
    }

    @Override
    public List<TenantRoomHistoryResponse> getTenantRoomHistory(
            Long tenantId) {

        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() ->
                        new RuntimeException("Tenant not found"));

        List<TenantRoomMapping> mappings =
                mappingRepository.findByTenantOrderByStartDateDesc(
                        tenant);

        List<TenantRoomHistoryResponse> history =
                new ArrayList<>();

        for (TenantRoomMapping mapping : mappings) {

            TenantRoomHistoryResponse response =
                    new TenantRoomHistoryResponse();

            response.setPgName(
                    mapping.getPg().getPgName());

            response.setRoomNo(
                    mapping.getRoom().getRoomNo());

            response.setBedNo(
                    mapping.getBed().getBedNo());

            response.setStartDate(
                    mapping.getStartDate());

            response.setEndDate(
                    mapping.getEndDate());

            response.setStatus(
                    mapping.getStatus());

            history.add(response);
        }

        return history;
    }
}