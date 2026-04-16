package com.example.MotoStack.EquipmentDomain.dto.brandDto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record EquipmentBrandResponseDTO(
        Long id,
        @Size(min = 2, max = 15, message = "Invalid brand!")
        @Pattern(regexp = "^[a-zA-Z\\s]*$", message = "Invalid characters found!")
        String brand
) { }
