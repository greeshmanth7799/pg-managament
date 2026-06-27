package com.pgmanagement.dto;

public class GenerateRentRequest {

    private Integer month;
    private Integer year;

    public GenerateRentRequest() {
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }
}