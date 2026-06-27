package com.pgmanagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pgmanagement.entity.Bed;
import com.pgmanagement.entity.Room;
import com.pgmanagement.entity.Tenant;
import com.pgmanagement.entity.TenantRoomMapping;

@Repository
public interface TenantRoomMappingRepository
        extends JpaRepository<TenantRoomMapping, Long> {

    // Get all active/vacated mappings
    List<TenantRoomMapping> findByStatus(String status);

    // Check whether tenant is already allocated
    boolean existsByTenantAndStatus(
            Tenant tenant,
            String status);

    // Fetch tenant allocation history
    List<TenantRoomMapping> findByTenantOrderByStartDateDesc(
            Tenant tenant);
    
    Optional<TenantRoomMapping> findByTenantAndStatus(
            Tenant tenant,
            String status);
    
    Optional<TenantRoomMapping> findByBedAndStatus(
            Bed bed,
            String status);
    
    List<TenantRoomMapping> findByRoomAndStatus(
            Room room,
            String status);

}