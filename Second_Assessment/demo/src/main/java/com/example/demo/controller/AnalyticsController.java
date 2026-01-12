package com.example.demo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.RevenueResponse;
import com.example.demo.service.WarehouseService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final WarehouseService warehouseService;

    public AnalyticsController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @Operation(summary = "Get projected revenue from SORTED packages")
    @PreAuthorize("hasAnyRole('MANAGER','DRIVER')")
    @GetMapping("/revenue")    
    public RevenueResponse revenue() {
        double rev = warehouseService.getSortedRevenue();
        return new RevenueResponse(rev);
    }
}
