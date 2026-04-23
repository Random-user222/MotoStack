package com.example.MotoStack.EquipmentDomain.repository;

import com.example.MotoStack.EquipmentDomain.entity.EquipmentBrandEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EquipmentBrandRepository extends JpaRepository<EquipmentBrandEntity, Long> {
    Optional<EquipmentBrandEntity> findByEquipmentBrand(String equipmentBrand);
}
