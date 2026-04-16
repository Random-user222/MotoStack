package com.example.MotoStack.MotorcyclesDomain.dto.modelDto;

public record ModelDTO(
        Long id,
        String model,
        Integer year,
        Double price,
        Integer horsePower,
        Integer capacity,
        String color,
        Integer stock
) { }
