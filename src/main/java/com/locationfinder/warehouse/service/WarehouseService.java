package com.locationfinder.warehouse.service;

import com.locationfinder.warehouse.dto.CreateBinDto;
import com.locationfinder.warehouse.dto.CreateItemDto;
import com.locationfinder.warehouse.dto.CreateRackDto;
import com.locationfinder.warehouse.entity.Bin;
import com.locationfinder.warehouse.entity.Item;
import com.locationfinder.warehouse.entity.Rack;
import com.locationfinder.warehouse.repository.BinRepository;
import com.locationfinder.warehouse.repository.ItemRepository;
import com.locationfinder.warehouse.repository.RackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final RackRepository rackRepository;
    private final BinRepository binRepository;
    private final ItemRepository itemRepository;

    /* ------------------------- RACKS ------------------------- */

    @Transactional
    public Rack createRack(CreateRackDto dto) {
        Rack r = Rack.builder()
                .code(dto.getCode())
                .description(dto.getDescription())
                .build();
        return rackRepository.save(r);
    }

    public Optional<Rack> findRackById(Long rackId) {
        return rackRepository.findById(rackId);
    }

    /* ------------------------- BINS ------------------------- */

    @Transactional
    public Bin createBin(Long rackId, CreateBinDto dto) {
        Rack rack = rackRepository.findById(rackId)
                .orElseThrow(() -> new RuntimeException("Rack not found: " + rackId));
        Bin bin = Bin.builder()
                .code(dto.getCode())
                .rack(rack)
                .build();
        Bin saved = binRepository.save(bin);
        // keep bidirectional convenience (optional)
        rack.getBins().add(saved);
        return saved;
    }

    public List<Bin> getBinsInRack(Long rackId) {
        return binRepository.findByRackId(rackId);
    }

    public Optional<Bin> findBinById(Long binId) {
        return binRepository.findById(binId);
    }

    /* ------------------------- ITEMS ------------------------- */

    @Transactional
    public Item createItem(Long binId, CreateItemDto dto) {
        Bin bin = binRepository.findById(binId)
                .orElseThrow(() -> new RuntimeException("Bin not found: " + binId));

        // Basic uniqueness check for SKU
        if (itemRepository.findBySku(dto.getSku()).isPresent()) {
            throw new RuntimeException("Item with SKU already exists: " + dto.getSku());
        }

        Item item = Item.builder()
                .sku(dto.getSku())
                .name(dto.getName())
                .quantity(dto.getQuantity() == null ? 0 : dto.getQuantity())
                .bin(bin)
                .build();

        Item saved = itemRepository.save(item);
        bin.getItems().add(saved); // maintain bidirectional relationship
        return saved;
    }

    public List<Item> getItemsInBin(Long binId) {
        return itemRepository.findByBinId(binId);
    }

    public Optional<Item> findItemBySku(String sku) {
        return itemRepository.findBySku(sku);
    }

    /* ------------------------- MOVE ITEM ------------------------- */

    /**
     * Move an item (by sku) to the target bin id. Returns updated Item.
     */
    @Transactional
    public Item moveItem(String sku, Long targetBinId) {
        Item item = itemRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Item not found for sku: " + sku));

        Bin target = binRepository.findById(targetBinId)
                .orElseThrow(() -> new RuntimeException("Target bin not found: " + targetBinId));

        // Use entity helper to keep relationships consistent
        item.assignToBin(target);

        // save item (owner of relation)
        return itemRepository.save(item);
    }

    /* ------------------------- OTHER HELPERS ------------------------- */

    @Transactional
    public void deleteItemById(Long id) {
        itemRepository.deleteById(id);
    }

    @Transactional
    public void deleteBinById(Long id) {
        // NOTE: orphanRemoval and cascade handle child items if configured
        binRepository.deleteById(id);
    }

    @Transactional
    public void deleteRackById(Long id) {
        rackRepository.deleteById(id);
    }
}
