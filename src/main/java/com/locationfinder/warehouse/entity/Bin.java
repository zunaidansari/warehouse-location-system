package com.locationfinder.warehouse.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "bin", uniqueConstraints = @UniqueConstraint(columnNames = {"code","rack_id"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bin {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String code; // e.g. B-01


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rack_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    private Rack rack;


    @OneToMany(mappedBy = "bin", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @Builder.Default
    private List<Item> items = new ArrayList<>();


    // convenience helpers
    public void addItem(Item item) {
        items.add(item);
        item.setBin(this);
    }


    public void removeItem(Item item) {
        items.remove(item);
        item.setBin(null);
    }
}