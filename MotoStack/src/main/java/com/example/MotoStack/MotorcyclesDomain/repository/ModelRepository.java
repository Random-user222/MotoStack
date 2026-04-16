package com.example.MotoStack.MotorcyclesDomain.repository;


import com.example.MotoStack.MotorcyclesDomain.entity.ModelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ModelRepository extends JpaRepository<ModelEntity,Long> {
    List<ModelEntity> findByBrandId(Long brandId);
}
