package com.example.demo.dto;

public class RevenueResponse {
    private double revenue;

    public RevenueResponse() {}

    public RevenueResponse(double revenue) {
        this.revenue = revenue;
    }

    public double getRevenue() {
        return revenue;
    }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }
}
