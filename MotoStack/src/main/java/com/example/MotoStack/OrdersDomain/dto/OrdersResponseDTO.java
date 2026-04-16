package com.example.MotoStack.OrdersDomain.dto;

public record OrdersResponseDTO(
        Long orderId,
        String firstName,
        String lastName,
        String model,
        String product,
        Integer quantity,
        Double totalPrice,
        String status,
        String orderDate
) { }
