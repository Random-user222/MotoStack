package com.example.MotoStack.MotorcyclesDomain.dto.modelDto;

public record ModelResponseDTO(
        Long id,
        String model,
        String brandName,
        Integer year,
        Double price,
        Integer horsePower,
        Integer capacity,
        String color,
        Integer stock,
        Integer soldQuantity
) { }
