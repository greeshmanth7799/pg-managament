package com.pgmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pgmanagement.entity.Room;
import com.pgmanagement.repository.RoomRepository;

@Service
public class RoomService {

    private final RoomRepository repository;

    public RoomService(RoomRepository repository) {
        this.repository = repository;
    }

    public Room createRoom(Room room) {
        return repository.save(room);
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
}