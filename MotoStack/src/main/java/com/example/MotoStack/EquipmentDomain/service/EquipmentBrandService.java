package com.example.MotoStack.EquipmentDomain.service;

import com.example.MotoStack.EquipmentDomain.dto.brandDto.EquipmentBrandRequestDTO;
import com.example.MotoStack.EquipmentDomain.dto.brandDto.EquipmentBrandResponseDTO;
import com.example.MotoStack.EquipmentDomain.dto.brandDto.EquipmentBrandUpdateDTO;
import com.example.MotoStack.EquipmentDomain.entity.EquipmentBrandEntity;
import java.util.List;

public interface EquipmentBrandService {
    EquipmentBrandResponseDTO createBrand(EquipmentBrandRequestDTO equipmentBrandRequestDTO);
    EquipmentBrandResponseDTO getBrandById(Long id);
    List<EquipmentBrandResponseDTO> getAllBrands();
    EquipmentBrandResponseDTO updateBrand(Long id, EquipmentBrandUpdateDTO equipmentBrandUpdateDTO);
    void deleteBrandById(Long id);

    public default EquipmentBrandResponseDTO toDTO(EquipmentBrandEntity equipmentBrandEntity) {
        return new EquipmentBrandResponseDTO(
                equipmentBrandEntity.getId(),
                equipmentBrandEntity.getEquipmentBrand()
        );
    }
}
