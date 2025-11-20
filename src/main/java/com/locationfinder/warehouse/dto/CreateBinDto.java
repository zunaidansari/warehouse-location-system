package com.locationfinder.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateBinDto {
    @NotBlank
    private String code;
}
