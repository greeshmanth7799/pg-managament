package com.pgmanagement.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.pgmanagement.entity.Bed;
import com.pgmanagement.entity.Room;
import com.pgmanagement.entity.PgMaster;
import com.pgmanagement.repository.BedRepository;
import com.pgmanagement.repository.RoomRepository;
import com.pgmanagement.repository.PgMasterRepository;

@Service
public class BedService {

    private final BedRepository bedRepository;
    private final RoomRepository roomRepository;
    private final PgMasterRepository pgMasterRepository;

    public BedService(BedRepository bedRepository, RoomRepository roomRepository, PgMasterRepository pgMasterRepository) {
        this.bedRepository = bedRepository;
        this.roomRepository = roomRepository;
        this.pgMasterRepository = pgMasterRepository;
    }

    // 1. Create / Add New Bed (Manage Beds)
    public Bed createBed(Bed bed) {
        // Fetch and attach full Room details to prevent null fields in response
        if (bed.getRoom() != null && bed.getRoom().getId() != null) {
            Room room = roomRepository.findById(bed.getRoom().getId())
                    .orElseThrow(() -> new RuntimeException("Room not found with ID: " + bed.getRoom().getId()));
            bed.setRoom(room);
        } else {
            throw new RuntimeException("Room allocation is required to create a bed");
        }

        // Fetch and attach full PG details to prevent null fields in response
        if (bed.getPg() != null && bed.getPg().getId() != null) {
            PgMaster pg = pgMasterRepository.findById(bed.getPg().getId())
                    .orElseThrow(() -> new RuntimeException("PG not found with ID: " + bed.getPg().getId()));
            bed.setPg(pg);
        } else {
            throw new RuntimeException("PG portfolio allocation is required to create a bed");
        }

        return bedRepository.save(bed);
    }

    // 2. Update Bed Details (Manage Beds)
    public Bed updateBed(Long id, Bed bedDetails) {
        Bed existingBed = bedRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bed not found with ID: " + id));

        String oldStatus = existingBed.getStatus();
        existingBed.setBedNo(bedDetails.getBedNo());
        existingBed.setStatus(bedDetails.getStatus());

        // Pull full Room/PG details to avoid null response issues
        if (bedDetails.getRoom() != null && bedDetails.getRoom().getId() != null) {
            Room room = roomRepository.findById(bedDetails.getRoom().getId())
                    .orElseThrow(() -> new RuntimeException("Room not found"));
            existingBed.setRoom(room);
        }
        if (bedDetails.getPg() != null && bedDetails.getPg().getId() != null) {
            PgMaster pg = pgMasterRepository.findById(bedDetails.getPg().getId())
                    .orElseThrow(() -> new RuntimeException("PG not found"));
            existingBed.setPg(pg);
        }

        // Save the bed update first
        Bed savedBed = bedRepository.save(existingBed);

        // Sync Room Counters if the bed status changed
        if (!oldStatus.equalsIgnoreCase(savedBed.getStatus())) {
            updateRoomOccupancyCounters(savedBed.getRoom());
        }

        return savedBed;
    }
    
    private void updateRoomOccupancyCounters(Room room) {
        // 1. Find all beds assigned to this specific room
        List<Bed> allBedsInRoom = bedRepository.findAll().stream()
                .filter(b -> b.getRoom().getId().equals(room.getId()))
                .toList();

        // 2. Count how many are currently marked as OCCUPIED
        long occupiedCount = allBedsInRoom.stream()
                .filter(b -> "OCCUPIED".equalsIgnoreCase(b.getStatus()))
                .count();

        // 3. Update the room object properties
        room.setOccupiedBeds((int) occupiedCount);

        // 4. Dynamically set room status based on the counts
        if (occupiedCount == 0) {
            room.setStatus("VACANT");
        } else if (occupiedCount >= room.getTotalBeds()) {
            room.setStatus("OCCUPIED");
        } else {
            room.setStatus("PARTIAL");
        }

        // 5. Save the updated room back to the database
        roomRepository.save(room);
    }

    // 3. View Bed Availability / Filter by Status
    public List<Bed> getBedsByStatus(String status) {
        return bedRepository.findByStatus(status);
    }

    // 4. Get Bed by ID
    public Bed getBedById(Long id) {
        return bedRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bed not found with ID: " + id));
    }

    // 5. Get All Beds
    public List<Bed> getAllBeds() {
        return bedRepository.findAll();
    }
}