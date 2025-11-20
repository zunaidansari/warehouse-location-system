package com.locationfinder.warehouse.entity;

import jakarta.persistence.*;
import lombok.*;


import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "rack")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rack {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true)
    private String code; // e.g. RACK-A1


    private String description;


    @OneToMany(mappedBy = "rack", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @Builder.Default
    private List<Bin> bins = new ArrayList<>();


    // convenience helpers
    public void addBin(Bin bin) {
        bins.add(bin);
        bin.setRack(this);
    }


    public void removeBin(Bin bin) {
        bins.remove(bin);
        bin.setRack(null);
    }
}