package com.example.MotoStack.MotorcyclesDomain.dto.brandDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BrandRequestDTO(
        @NotBlank (message = "Brand name is required!")
        @Size(min = 2, max = 10, message = "Brand name must to be a valid one!")
        String brand
) { }
