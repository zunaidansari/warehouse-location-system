package com.locationfinder.warehouse.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateRackDto {
    @NotBlank
    private String code;

    private String description;
}
