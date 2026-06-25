package com.pgmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "room")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomNo;

    private String sharingType;

    private String balconyType;

    private Integer totalBeds;

    private Integer occupiedBeds;

    private Double roomRent;

    private Double perBedRent;

    private String status;

    @ManyToOne
    @JoinColumn(name = "pg_id")
    private PgMaster pg;

    public Room() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public String getSharingType() {
        return sharingType;
    }

    public void setSharingType(String sharingType) {
        this.sharingType = sharingType;
    }

    public String getBalconyType() {
        return balconyType;
    }

    public void setBalconyType(String balconyType) {
        this.balconyType = balconyType;
    }

    public Integer getTotalBeds() {
        return totalBeds;
    }

    public void setTotalBeds(Integer totalBeds) {
        this.totalBeds = totalBeds;
    }

    public Integer getOccupiedBeds() {
        return occupiedBeds;
    }

    public void setOccupiedBeds(Integer occupiedBeds) {
        this.occupiedBeds = occupiedBeds;
    }

    public Double getRoomRent() {
        return roomRent;
    }

    public void setRoomRent(Double roomRent) {
        this.roomRent = roomRent;
    }

    public Double getPerBedRent() {
        return perBedRent;
    }

    public void setPerBedRent(Double perBedRent) {
        this.perBedRent = perBedRent;
    }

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
}