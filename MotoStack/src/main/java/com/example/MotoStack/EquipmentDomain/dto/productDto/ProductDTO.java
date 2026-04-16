package com.example.MotoStack.EquipmentDomain.dto.productDto;

public record ProductDTO(
        Long id,
        String productName,
        String material,
        String typeEquipment,
        Double price
) { }
