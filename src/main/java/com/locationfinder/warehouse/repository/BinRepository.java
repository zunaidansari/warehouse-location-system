package com.locationfinder.warehouse.repository;

import com.locationfinder.warehouse.entity.Bin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface BinRepository extends JpaRepository<Bin, Long> {
    List<Bin> findByRackId(Long rackId);
}