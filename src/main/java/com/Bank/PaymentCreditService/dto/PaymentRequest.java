package com.Bank.PaymentCreditService.dto;

public class PaymentRequest {
    private Double amount;
    private String mode;

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }
}
