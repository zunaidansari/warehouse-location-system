package com.locationfinder.warehouse.repository;

import com.locationfinder.warehouse.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;


public interface ItemRepository extends JpaRepository<Item, Long> {
    Optional<Item> findBySku(String sku);
    List<Item> findByBinId(Long binId);
}