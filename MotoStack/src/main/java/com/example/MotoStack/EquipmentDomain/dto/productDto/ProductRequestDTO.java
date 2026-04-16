package com.example.MotoStack.EquipmentDomain.dto.productDto;

import jakarta.validation.constraints.NotNull;

public record ProductRequestDTO(
        String productName,

        @NotNull
        Long brandId,

        String material,
        String typeEquipment,
        Double price
) { }
