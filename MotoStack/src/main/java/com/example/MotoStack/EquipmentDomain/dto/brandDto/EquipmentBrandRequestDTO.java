package com.example.MotoStack.EquipmentDomain.dto.brandDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EquipmentBrandRequestDTO(
        @NotBlank(message = "Brand name is required!")
        @Size(min = 2, max = 15, message = "Brand name must to be a valid one!")
        String brand
) { }
