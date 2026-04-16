package com.example.MotoStack.OrdersDomain.dto;

public record OrdersRequestDTO(
        Long userId,
        Long modelId,
        Long productId,
        Integer quantity
) {
}
