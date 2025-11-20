package com.locationfinder.warehouse.controller;

import com.locationfinder.warehouse.dto.CreateRackDto;
import com.locationfinder.warehouse.entity.Rack;
import com.locationfinder.warehouse.entity.Bin;
import com.locationfinder.warehouse.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/racks")
@RequiredArgsConstructor
@Validated
public class RackController {

    private final WarehouseService warehouseService;

    @PostMapping
    public ResponseEntity<Rack> createRack(@Valid @RequestBody CreateRackDto dto) {
        Rack created = warehouseService.createRack(dto);
        return ResponseEntity.created(URI.create("/api/racks/" + created.getId())).body(created);
    }

    @GetMapping("/{rackId}")
    public ResponseEntity<Rack> getRack(@PathVariable Long rackId) {
        return warehouseService.findRackById(rackId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{rackId}/bins")
    public ResponseEntity<List<Bin>> getBinsInRack(@PathVariable Long rackId) {
        List<Bin> bins = warehouseService.getBinsInRack(rackId);
        return ResponseEntity.ok(bins);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRack(@PathVariable Long id) {
        warehouseService.deleteRackById(id);
        return ResponseEntity.noContent().build();
    }
}
