package com.locationfinder.warehouse.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "item")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true)
    private String sku; // stock keeping unit


    private String name;


    @Column(nullable = false)
    private Integer quantity = 0;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bin_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    private Bin bin;


    // helper to change bin
    public void assignToBin(Bin target) {
        if (this.bin != null) {
            this.bin.getItems().remove(this);
        }
        this.bin = target;
        if (target != null && !target.getItems().contains(this)) {
            target.getItems().add(this);
        }
    }
}