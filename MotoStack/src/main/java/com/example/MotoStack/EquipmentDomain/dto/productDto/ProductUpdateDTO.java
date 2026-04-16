package com.example.MotoStack.EquipmentDomain.dto.productDto;

public record ProductUpdateDTO(
        String productName,
        String material,
        String typeEquipment,
        Double price
) { }
