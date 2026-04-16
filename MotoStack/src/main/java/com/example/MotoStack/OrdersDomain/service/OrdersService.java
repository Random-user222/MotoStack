package com.example.MotoStack.OrdersDomain.service;

import com.example.MotoStack.OrdersDomain.dto.OrdersRequestDTO;
import com.example.MotoStack.OrdersDomain.dto.OrdersResponseDTO;
import com.example.MotoStack.OrdersDomain.dto.OrdersUpdateDTO;
import com.example.MotoStack.OrdersDomain.entity.OrdersEntity;

import java.util.List;

public interface OrdersService {
    OrdersResponseDTO placeOrder(OrdersRequestDTO ordersRequestDTO);
    List<OrdersResponseDTO> getAllOrders();
    OrdersResponseDTO getOrderById(Long id);
    List<OrdersResponseDTO> getUserOrderHistory(Long userId);
    OrdersResponseDTO updateStatus(Long orderId, OrdersUpdateDTO ordersUpdateDTO);

    public default OrdersResponseDTO toDTO (OrdersEntity ordersEntity) {
        return new OrdersResponseDTO(
                ordersEntity.getId(),
                ordersEntity.getUser().getFirstName(),
                ordersEntity.getUser().getLastName(),
                ordersEntity.getModel() != null ? ordersEntity.getModel().getModel() : "Motorcycle",
                ordersEntity.getProduct() != null ? ordersEntity.getProduct().getProductName() : "Equipment",
                ordersEntity.getQuantity(),
                ordersEntity.getPrice(),
                ordersEntity.getStatus().name(),
                ordersEntity.getOrderDate().toString()
        );
    }
}
