package com.example.MotoStack.OrdersDomain.controller;

import com.example.MotoStack.OrdersDomain.dto.OrdersRequestDTO;
import com.example.MotoStack.OrdersDomain.dto.OrdersResponseDTO;
import com.example.MotoStack.OrdersDomain.dto.OrdersUpdateDTO;
import com.example.MotoStack.OrdersDomain.service.OrdersService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("api/orders")
@RequiredArgsConstructor
public class OrdersController {

    private final OrdersService ordersService;

    @PostMapping("/place")
    public OrdersResponseDTO placeOrder(@RequestBody OrdersRequestDTO ordersRequestDTO) {
        return ordersService.placeOrder(ordersRequestDTO);
    }

    @GetMapping
    public List<OrdersResponseDTO> getAllOrders() {
        return ordersService.getAllOrders();
    }

    @GetMapping("/{id}")
    public OrdersResponseDTO getOrderById(@PathVariable Long id) {
        return ordersService.getOrderById(id);
    }

    @GetMapping("users/{userId}/history")
    public List<OrdersResponseDTO> getOrdersByUserId(@PathVariable Long userId) {
        return ordersService.getUserOrderHistory(userId);
    }

    @PutMapping("/{id}/status")
    public OrdersResponseDTO updateOrder(Long id, @RequestBody OrdersUpdateDTO ordersUpdateDTO) {
        return ordersService.updateStatus(id, ordersUpdateDTO);
    }
}
