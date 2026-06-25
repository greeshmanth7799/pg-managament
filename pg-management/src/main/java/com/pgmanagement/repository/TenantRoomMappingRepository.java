package com.pgmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pgmanagement.entity.TenantRoomMapping;

@Repository
public interface TenantRoomMappingRepository extends JpaRepository<TenantRoomMapping, Long> {

    List<TenantRoomMapping> findByStatus(String status);
    
    

}