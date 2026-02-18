package com.klu.retailorder.dto;

public class SalesReportDto {

    private double totalSales;

    public SalesReportDto() {}

    public SalesReportDto(double totalSales) {
        this.totalSales = totalSales;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }
}
