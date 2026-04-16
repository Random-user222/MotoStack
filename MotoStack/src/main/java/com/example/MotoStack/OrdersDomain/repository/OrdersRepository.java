package com.example.MotoStack.OrdersDomain.repository;

import com.example.MotoStack.OrdersDomain.entity.OrdersEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrdersRepository extends JpaRepository<OrdersEntity,Long> {
    Optional<OrdersEntity> findByUserId(Long userId);

    List<OrdersEntity> findHistoryOrdersByUserId(Long userId);
}
