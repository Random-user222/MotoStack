package com.example.MotoStack.MotorcyclesDomain.dto.modelDto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ModelRequestDTO(
        @NotBlank
        String model,

        @NotNull
        Long brandId,

        @Min(2010)
        Integer year,
        Double price,
        Integer horsePower,
        Integer capacity,
        String color,

        @Min(0)
        Integer stock
) { }
