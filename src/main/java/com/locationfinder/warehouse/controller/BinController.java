package com.locationfinder.warehouse.controller;

import com.locationfinder.warehouse.dto.CreateBinDto;
import com.locationfinder.warehouse.entity.Bin;
import com.locationfinder.warehouse.entity.Item;
import com.locationfinder.warehouse.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

        import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@Validated
public class BinController {

    private final WarehouseService warehouseService;

    @PostMapping("/api/racks/{rackId}/bins")
    public ResponseEntity<Bin> createBin(@PathVariable Long rackId, @Valid @RequestBody CreateBinDto dto) {
        Bin created = warehouseService.createBin(rackId, dto);
        return ResponseEntity.created(URI.create("/api/bins/" + created.getId())).body(created);
    }

    @GetMapping("/api/bins/{binId}")
    public ResponseEntity<Bin> getBin(@PathVariable Long binId) {
        return warehouseService.findBinById(binId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/api/bins/{binId}/items")
    public ResponseEntity<List<Item>> getItemsInBin(@PathVariable Long binId) {
        List<Item> items = warehouseService.getItemsInBin(binId);
        return ResponseEntity.ok(items);
    }

    // delete bin
    @DeleteMapping("/api/bins/{id}")
    public ResponseEntity<Void> deleteBin(@PathVariable Long id) {
        warehouseService.deleteBinById(id);
        return ResponseEntity.noContent().build();
    }

}
