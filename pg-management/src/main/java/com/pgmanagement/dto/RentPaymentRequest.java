package com.pgmanagement.dto;

public class RentPaymentRequest {

    private Double paidAmount;

    private String paymentMode;

    public RentPaymentRequest() {
    }

    public Double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(Double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }
}