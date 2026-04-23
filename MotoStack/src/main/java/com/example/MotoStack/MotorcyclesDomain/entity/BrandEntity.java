package com.example.MotoStack.MotorcyclesDomain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table (name = "motorcycle_brands")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BrandEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String motorcyclesBrand;

    @OneToMany(mappedBy = "motorcyclesBrand", cascade = CascadeType.ALL)
    private List<ModelEntity> models;
}
