package com.example.MotoStack.EquipmentDomain.repository;

import com.example.MotoStack.EquipmentDomain.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByEquipmentBrand_Id(Long equipmentBrandId);
}
