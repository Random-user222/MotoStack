package com.example.MotoStack.OrdersDomain.entity;

import com.example.MotoStack.EquipmentDomain.entity.ProductEntity;
import com.example.MotoStack.MotorcyclesDomain.entity.ModelEntity;
import com.example.MotoStack.OrdersDomain.StatusOrder;
import com.example.MotoStack.UserDomain.entity.UserEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table (name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdersEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "user_id")
    private UserEntity user;

    @ManyToOne
    @JoinColumn (name = "model_id")
    private ModelEntity model;

    @ManyToOne
    @JoinColumn (name = "product_id")
    private ProductEntity product;

    private Integer quantity;
    private Double price;

    @Column
    private LocalDateTime orderDate;

    @Enumerated
    private StatusOrder status;
}
