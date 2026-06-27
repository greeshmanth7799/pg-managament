package com.pgmanagement.dto;

import java.util.List;

public class RoomDetailsResponse {

    private String pgName;
    private String roomNo;
    private String sharingType;
    private String balconyType;

    private Integer totalBeds;
    private Integer occupiedBeds;

    private String status;

    private List<BedDetailsResponse> beds;

    public String getPgName() {
        return pgName;
    }

    public void setPgName(String pgName) {
        this.pgName = pgName;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<BedDetailsResponse> getBeds() {
        return beds;
    }

    public void setBeds(List<BedDetailsResponse> beds) {
        this.beds = beds;
    }
}