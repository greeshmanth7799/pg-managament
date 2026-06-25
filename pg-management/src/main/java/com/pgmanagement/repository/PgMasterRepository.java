package com.pgmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pgmanagement.entity.PgMaster;

@Repository
public interface PgMasterRepository extends JpaRepository<PgMaster, Long> {

}