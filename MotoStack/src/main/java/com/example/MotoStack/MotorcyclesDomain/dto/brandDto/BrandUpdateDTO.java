package com.example.MotoStack.MotorcyclesDomain.dto.brandDto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record BrandUpdateDTO(
        @Size(min = 2, max = 10, message = "Invalid brand!")
        @Pattern(regexp = "^[a-zA-Z\\s]*$", message = "Invalid characters found!")
        String brand
) { }
