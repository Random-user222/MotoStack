package com.example.MotoStack.MotorcyclesDomain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "models")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ModelEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;

    @ManyToOne
    @JoinColumn(name = "motorcycles_brand_id", nullable = false)
    private BrandEntity motorcyclesBrand;

    private Integer year;
    private Double price;
    private Integer horsePower;
    private Integer capacity;
    private String color;

    @Column (name = "sold_quantity")
    private Integer soldQuantity = 0;
    private Integer stock;
}
