package com.example.MotoStack.EquipmentDomain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table (name = "equipment_brands")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EquipmentBrandEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String equipmentBrand;

    @OneToMany(mappedBy = "equipmentBrand", cascade = CascadeType.ALL)
    private List<ProductEntity> products;
}
