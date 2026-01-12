package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.example.demo.dto.PackageCreateRequest;
import com.example.demo.model.Package;
import com.example.demo.model.Status;

import jakarta.annotation.PreDestroy;

@Service
public class WarehouseService {
    private final Map<String, Package> store = new ConcurrentHashMap<>();
    private final AtomicInteger pendingCount = new AtomicInteger(0);
    private final AtomicInteger sortedCount = new AtomicInteger(0);
    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    public Package createPackage(PackageCreateRequest req) {
        String id = UUID.randomUUID().toString();
        Package p = new Package();
        p.setId(id);
        p.setDestination(req.getDestination());
        p.setWeight(req.getWeight());
        p.setDeliveryType(req.getDeliveryType());
        p.setStatus(Status.PENDING.name());
        store.put(id, p);
        pendingCount.incrementAndGet();
        return p;
    }

    public void scanPackageAsync(Package p) {
        executor.submit(() -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            // update status to SORTED
            Package existing = store.get(p.getId());
            if (existing != null) {
                existing.setStatus(Status.SORTED.name());
                pendingCount.decrementAndGet();
                sortedCount.incrementAndGet();
            }
        });
    }

    public double getSortedRevenue() {
        double sum = 0.0;
        for (Package p : store.values()) {
            if (Status.SORTED.name().equals(p.getStatus())) {
                sum += p.getWeight() * 2.5;
            }
        }
        return sum;
    }

    public int getPendingCount() {
        return pendingCount.get();
    }

    public int getSortedCount() {
        return sortedCount.get();
    }

    public Package getById(String id) {
        return store.get(id);
    }

    public List<Package> listAll() {
        return new ArrayList<>(store.values());
    }

    @PreDestroy
    public void shutdown() {
        executor.shutdownNow();
    }
}
