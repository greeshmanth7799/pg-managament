package com.pgmanagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pgmanagement.entity.Bed;

@Repository
public interface BedRepository extends JpaRepository<Bed, Long> {

    List<Bed> findByStatus(String status);
    
    Optional<Bed> findByBedNoAndPgId(
            String bedNo,
            Long pgId);
    
    List<Bed> findByRoomId(Long roomId);

}
