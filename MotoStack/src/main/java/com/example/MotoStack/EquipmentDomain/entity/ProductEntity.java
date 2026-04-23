package com.example.MotoStack.EquipmentDomain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    @ManyToOne
    @JoinColumn(name = "equipment_brand_id", nullable = false)
    private EquipmentBrandEntity equipmentBrand;

    private String material;
    private String typeEquipment;
    private Double price;
    private Integer quantity;
}
