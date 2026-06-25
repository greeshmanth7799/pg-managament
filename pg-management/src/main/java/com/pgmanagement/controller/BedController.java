package com.pgmanagement.controller;

import com.pgmanagement.entity.Bed;
import com.pgmanagement.service.BedService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beds")
@CrossOrigin(origins = "*") // Adjust based on your front-end hosting details
public class BedController {

    private final BedService bedService;

    public BedController(BedService bedService) {
        this.bedService = bedService;
    }

    /**
     * Epic 3: Bed Management - Create Bed
     * POST /api/beds
     */
    @PostMapping
    public ResponseEntity<Bed> createBed(@RequestBody Bed bed) {
        Bed createdBed = bedService.createBed(bed);
        return new ResponseEntity<>(createdBed, HttpStatus.CREATED);
    }

    /**
     * Epic 3: Bed Management - Modify/Manage Bed Information
     * PUT /api/beds/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Bed> updateBed(@PathVariable Long id, @RequestBody Bed bedDetails) {
        Bed updatedBed = bedService.updateBed(id, bedDetails);
        return ResponseEntity.ok(updatedBed);
    }

    /**
     * Epic 3: Bed Management - View Bed Availability
     * GET /api/beds/status/{status} (e.g., VACANT, OCCUPIED)
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Bed>> getBedsByStatus(@PathVariable String status) {
        List<Bed> beds = bedService.getBedsByStatus(status);
        return ResponseEntity.ok(beds);
    }

    /**
     * GET /api/beds/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Bed> getBedById(@PathVariable Long id) {
        Bed bed = bedService.getBedById(id);
        return ResponseEntity.ok(bed);
    }

    /**
     * GET /api/beds
     */
    @GetMapping
    public ResponseEntity<List<Bed>> getAllBeds() {
        List<Bed> beds = bedService.getAllBeds();
        return ResponseEntity.ok(beds);
    }
}