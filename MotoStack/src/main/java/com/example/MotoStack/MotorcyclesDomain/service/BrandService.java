package com.example.MotoStack.MotorcyclesDomain.service;

import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandRequestDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandResponseDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandUpdateDTO;
import com.example.MotoStack.MotorcyclesDomain.entity.BrandEntity;

import java.util.List;

public interface BrandService {
   public BrandResponseDTO createBrand(BrandRequestDTO brandRequestDTO);
    public BrandResponseDTO getBrandById(Long id);
    public BrandResponseDTO getBrandByName(String brandName);
    public List<BrandResponseDTO> getAllBrands();
    public BrandResponseDTO updateBrand(Long id, BrandUpdateDTO brandUpdateDTO);
    void deleteBrandById(Long id);

    public default BrandResponseDTO toDTO(BrandEntity brandEntity) {
        return new BrandResponseDTO(
                brandEntity.getId(),
                brandEntity.getMotorcyclesBrand()
        );
    }
}
