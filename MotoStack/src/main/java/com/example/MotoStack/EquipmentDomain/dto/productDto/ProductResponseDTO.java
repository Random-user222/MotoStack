package com.example.MotoStack.EquipmentDomain.dto.productDto;

public record ProductResponseDTO(
        Long id,
        String productName,
        String brand,
        String material,
        String typeEquipment,
        Double price,
        Integer soldQuantity
) { }
