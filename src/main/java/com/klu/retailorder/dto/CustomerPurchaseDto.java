package com.klu.retailorder.dto;

public class CustomerPurchaseDto {

    private String customerName;
    private double totalSpent;

    public CustomerPurchaseDto() {}

    public CustomerPurchaseDto(String customerName, double totalSpent) {
        this.customerName = customerName;
        this.totalSpent = totalSpent;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(double totalSpent) {
        this.totalSpent = totalSpent;
    }
}
