package com.locationfinder.warehouse.controller;

import com.locationfinder.warehouse.dto.CreateItemDto;
import com.locationfinder.warehouse.entity.Item;
import com.locationfinder.warehouse.service.WarehouseService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@Validated
public class ItemController {

    private final WarehouseService warehouseService;

    @PostMapping("/api/bins/{binId}/items")
    public ResponseEntity<Item> createItem(@PathVariable Long binId, @Valid @RequestBody CreateItemDto dto) {
        Item created = warehouseService.createItem(binId, dto);
        return ResponseEntity.created(URI.create("/api/items/" + created.getSku())).body(created);
    }

    @GetMapping("/api/items/{sku}")
    public ResponseEntity<Item> getItem(@PathVariable String sku) {
        return warehouseService.findItemBySku(sku)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/api/items/{sku}/move")
    public ResponseEntity<Item> moveItem(@PathVariable String sku, @Valid @RequestBody MoveItemDto dto) {
        Item moved = warehouseService.moveItem(sku, dto.getTargetBinId());
        return ResponseEntity.ok(moved);
    }

    @DeleteMapping("/api/items/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        warehouseService.deleteItemById(id);
        return ResponseEntity.noContent().build();
    }

    @Data
    public static class MoveItemDto {
        @NotNull
        private Long targetBinId;
    }
}
