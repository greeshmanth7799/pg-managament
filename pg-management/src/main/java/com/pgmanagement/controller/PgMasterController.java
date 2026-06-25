package com.pgmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pgmanagement.entity.PgMaster;
import com.pgmanagement.service.PgMasterService;

@RestController
@RequestMapping("/api/pgs")
@CrossOrigin(origins = "*")
public class PgMasterController {

    @Autowired
    private PgMasterService pgMasterService;

    // Add New PG
    @PostMapping
    public PgMaster createPg(@RequestBody PgMaster pg) {
        return pgMasterService.createPg(pg);
    }

    // View All PGs
    @GetMapping
    public List<PgMaster> getAllPgs() {
        return pgMasterService.getAllPgs();
    }

    // View PG By Id
    @GetMapping("/{id}")
    public PgMaster getPgById(@PathVariable Long id) {
        return pgMasterService.getPgById(id);
    }

    // Edit PG Details
    @PutMapping("/{id}")
    public PgMaster updatePg(@PathVariable Long id,
                             @RequestBody PgMaster pg) {
        return pgMasterService.updatePg(id, pg);
    }

    // Delete PG
    @DeleteMapping("/{id}")
    public String deletePg(@PathVariable Long id) {
        pgMasterService.deletePg(id);
        return "PG deleted successfully";
    }
}