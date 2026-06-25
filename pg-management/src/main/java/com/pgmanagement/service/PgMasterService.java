package com.pgmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pgmanagement.entity.PgMaster;
import com.pgmanagement.repository.PgMasterRepository;

@Service
public class PgMasterService {

    private final PgMasterRepository repository;

    public PgMasterService(PgMasterRepository repository) {
        this.repository = repository;
    }

    public PgMaster createPg(PgMaster pg) {
        return repository.save(pg);
    }

    public List<PgMaster> getAllPgs() {
        return repository.findAll();
    }

    public PgMaster getPgById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("PG Not Found"));
    }

    public PgMaster updatePg(Long id, PgMaster pg) {

        PgMaster existing = getPgById(id);

        existing.setPgName(pg.getPgName());
        existing.setAddress(pg.getAddress());
        existing.setManagerName(pg.getManagerName());
        existing.setPhoneNumber(pg.getPhoneNumber());
        existing.setStatus(pg.getStatus());

        return repository.save(existing);
    }

    public void deletePg(Long id) {
        repository.deleteById(id);
    }
}