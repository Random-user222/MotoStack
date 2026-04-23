package com.example.MotoStack.MotorcyclesDomain.repository;

import com.example.MotoStack.MotorcyclesDomain.entity.BrandEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BrandRepository extends JpaRepository<BrandEntity, Long> {
    Optional<BrandEntity> findByMotorcyclesBrand(String motorcyclesBrand);

}
