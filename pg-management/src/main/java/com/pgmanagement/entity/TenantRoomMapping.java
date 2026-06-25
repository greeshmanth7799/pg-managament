package com.pgmanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tenant_room_mapping")
public class TenantRoomMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @ManyToOne
    @JoinColumn(name = "bed_id")
    private Bed bed;
    
    @ManyToOne
    @JoinColumn(name = "pg_id")
    private PgMaster pg;

    private LocalDate startDate;

//    private LocalDate endDate;

    private String status;

    public TenantRoomMapping() {
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Tenant getTenant() {
		return tenant;
	}

	public void setTenant(Tenant tenant) {
		this.tenant = tenant;
	}

	public Room getRoom() {
		return room;
	}

	public void setRoom(Room room) {
		this.room = room;
	}

	public Bed getBed() {
		return bed;
	}

	public void setBed(Bed bed) {
		this.bed = bed;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

//	public LocalDate getEndDate() {
//		return endDate;
//	}

//	public void setEndDate(LocalDate endDate) {
//		this.endDate = endDate;
//	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public PgMaster getPg() {
		return pg;
	}

	public void setPg(PgMaster pg) {
		this.pg = pg;
	}

    // Getters and Setters
}