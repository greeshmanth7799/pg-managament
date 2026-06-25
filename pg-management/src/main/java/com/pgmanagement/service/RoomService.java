package com.pgmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pgmanagement.entity.Bed;
import com.pgmanagement.entity.PgMaster;
import com.pgmanagement.entity.Room;
import com.pgmanagement.repository.BedRepository;
import com.pgmanagement.repository.PgMasterRepository;
import com.pgmanagement.repository.RoomRepository;

@Service
public class RoomService {

	private final RoomRepository repository;
    private final PgMasterRepository pgMasterRepository; // Add this
    private final BedRepository bedRepository;

    public RoomService(RoomRepository repository, PgMasterRepository pgMasterRepository, BedRepository bedRepository) {
        this.repository = repository;
        this.pgMasterRepository = pgMasterRepository;
        this.bedRepository = bedRepository;
    }
    
    public Room createRoom(Room room) {
        // 1. Fetch full PG details to ensure data integrity
        if (room.getPg() != null && room.getPg().getId() != null) {
            PgMaster fullPg = pgMasterRepository.findById(room.getPg().getId())
                    .orElseThrow(() -> new RuntimeException("PG Portfolio not found with ID: " + room.getPg().getId()));
            room.setPg(fullPg);
        } else {
            throw new RuntimeException("PG allocation details are required to create a room");
        }

        // 2. Save the room first to generate its unique room ID
        Room savedRoom = repository.save(room);
        
        // 3. Automatically generate beds based on totalBeds count
        if (savedRoom.getTotalBeds() != null && savedRoom.getTotalBeds() > 0) {
            char bedSuffix = 'A';
            for (int i = 0; i < savedRoom.getTotalBeds(); i++) {
                Bed autoBed = new Bed();
                // Generates naming structure: e.g., "105-A", "105-B"
                autoBed.setBedNo(savedRoom.getRoomNo() + "-" + bedSuffix);
                autoBed.setStatus("VACANT");
                autoBed.setRoom(savedRoom);
                autoBed.setPg(savedRoom.getPg());
                
                bedRepository.save(autoBed);
                bedSuffix++; // Moves from 'A' to 'B', then 'C', etc.
            }
        }

        return savedRoom;
    }

    public List<Room> getAllRooms() {
        return repository.findAll();
    }

    public Room getRoomById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room Not Found"));
    }

    public Room getRoomByNumber(String roomNo) {

        return repository.findByRoomNo(roomNo)
                .orElseThrow(() -> new RuntimeException("Room Not Found"));
    }

    public List<Room> getRoomsByStatus(String status) {
        return repository.findByStatus(status);
    }
    
    public Room updateRoom(Long id, Room roomDetails) {
        Room existingRoom = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room Not Found with ID: " + id));
        
        existingRoom.setRoomNo(roomDetails.getRoomNo());
        existingRoom.setSharingType(roomDetails.getSharingType());
        existingRoom.setBalconyType(roomDetails.getBalconyType());
        existingRoom.setTotalBeds(roomDetails.getTotalBeds());
        existingRoom.setOccupiedBeds(roomDetails.getOccupiedBeds());
        existingRoom.setRoomRent(roomDetails.getRoomRent());
        existingRoom.setPerBedRent(roomDetails.getPerBedRent());
        existingRoom.setStatus(roomDetails.getStatus());

        if (roomDetails.getPg() != null && roomDetails.getPg().getId() != null) {
            PgMaster fullPg = pgMasterRepository.findById(roomDetails.getPg().getId())
                    .orElseThrow(() -> new RuntimeException("PG Portfolio not found with ID: " + roomDetails.getPg().getId()));
            existingRoom.setPg(fullPg);
        }

        return repository.save(existingRoom);
    }
}