package com.pgmanagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pgmanagement.entity.Room;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByStatus(String status);

    Optional<Room> findByRoomNo(String roomNo);

    List<Room> findBySharingType(String sharingType);
    
    Optional<Room> findByRoomNoAndPgId(
            String roomNo,
            Long pgId);

}