package com.locationfinder.warehouse.repository;

import com.locationfinder.warehouse.entity.Rack;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RackRepository extends JpaRepository<Rack, Long> {
}