package com.locationfinder.warehouse.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateItemDto {

    @NotBlank
    private String sku;

    @NotBlank
    private String name;

    @Min(0)
    private Integer quantity;
}
