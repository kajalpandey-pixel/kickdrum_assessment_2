package com.example.demo.controller;

import com.example.demo.dto.PackageCreateRequest;
import com.example.demo.model.DeliveryType;
import com.example.demo.model.Package;
import com.example.demo.service.WarehouseService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/packages")
public class PackageController {

    private final WarehouseService warehouseService;

    public PackageController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @Operation(summary = "Accept a new package and start async scan")
    @PreAuthorize("hasRole('MANAGER')")
    @PostMapping
    public ResponseEntity<?> createPackage(@Valid @RequestBody PackageCreateRequest req, BindingResult br) {
        if (br.hasErrors()) {
            return ResponseEntity.badRequest().body(br.getAllErrors());
        }
        String dt = req.getDeliveryType();
        if (!(DeliveryType.STANDARD.name().equals(dt) || DeliveryType.EXPRESS.name().equals(dt))) {
            return ResponseEntity.badRequest().body("deliveryType must be STANDARD or EXPRESS");
        }
        Package created = warehouseService.createPackage(req);
        warehouseService.scanPackageAsync(created);
        return ResponseEntity.accepted().body(created);
    }
}
