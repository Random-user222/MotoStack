package com.example.MotoStack.MotorcyclesDomain.service;

import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandRequestDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandResponseDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandUpdateDTO;
import com.example.MotoStack.MotorcyclesDomain.entity.BrandEntity;

import java.util.List;

public interface BrandService {
    BrandResponseDTO createBrand(BrandRequestDTO brandRequestDTO);
    BrandResponseDTO getBrandById(Long id);
    List<BrandResponseDTO> getAllBrands();
    BrandResponseDTO updateBrand(Long id, BrandUpdateDTO brandUpdateDTO);
    void deleteBrandById(Long id);

    public default BrandResponseDTO toDTO(BrandEntity brandEntity) {
        return new BrandResponseDTO(
                brandEntity.getId(),
                brandEntity.getBrand()
        );
    }
}
