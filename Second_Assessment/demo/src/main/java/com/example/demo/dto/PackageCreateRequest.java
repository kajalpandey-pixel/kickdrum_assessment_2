package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PackageCreateRequest {
    @NotBlank(message = "destination is required")
    private String destination;

    @NotNull(message = "weight is required")
    @Positive(message = "weight must be > 0")
    private Double weight;

    @NotBlank(message = "deliveryType is required and must be STANDARD or EXPRESS")
    private String deliveryType;

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }
}
