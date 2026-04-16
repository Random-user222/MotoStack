package com.example.MotoStack.MotorcyclesDomain.dto.modelDto;

import jakarta.persistence.criteria.CriteriaBuilder;

public record ModelUpdateDTO(
        String model,
        Integer year,
        Double price,
        Integer horsePower,
        Integer capacity,
        String color,
        Integer stock
) { }
