package com.example.MotoStack.EquipmentDomain.service;

import com.example.MotoStack.EquipmentDomain.dto.brandDto.EquipmentBrandRequestDTO;
import com.example.MotoStack.EquipmentDomain.dto.brandDto.EquipmentBrandResponseDTO;
import com.example.MotoStack.EquipmentDomain.dto.brandDto.EquipmentBrandUpdateDTO;
import com.example.MotoStack.EquipmentDomain.entity.EquipmentBrandEntity;
import com.example.MotoStack.EquipmentDomain.repository.EquipmentBrandRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentBrandServiceImpl implements EquipmentBrandService {

    private final EquipmentBrandRepository equipmentBrandRepository;

    public EquipmentBrandServiceImpl(EquipmentBrandRepository equipmentBrandRepository) {
        this.equipmentBrandRepository = equipmentBrandRepository;
    }

    public EquipmentBrandResponseDTO createBrand(EquipmentBrandRequestDTO equipmentBrandRequestDTO) {
        equipmentBrandRepository.findByEquipmentBrand(equipmentBrandRequestDTO.brand())
                .ifPresent(brandEntity -> {throw new RuntimeException("Brand already exists");});

        EquipmentBrandEntity equipmentBrandEntity = new EquipmentBrandEntity();
        equipmentBrandEntity.setEquipmentBrand(equipmentBrandRequestDTO.brand());
        return toDTO(equipmentBrandRepository.save(equipmentBrandEntity));
    }

    public EquipmentBrandResponseDTO getBrandById(Long id) {
        return toDTO(equipmentBrandRepository.findById(id).orElseThrow(() -> new RuntimeException("Brand Not Found")));
    }

    public List<EquipmentBrandResponseDTO> getAllBrands(){
        return equipmentBrandRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public EquipmentBrandResponseDTO updateBrand(Long id, EquipmentBrandUpdateDTO equipmentBrandUpdateDTO) {
        EquipmentBrandEntity equipmentBrandEntity = equipmentBrandRepository.findById(id).orElseThrow(() -> new RuntimeException("Brand Not Found"));
        equipmentBrandEntity.setEquipmentBrand(equipmentBrandUpdateDTO.brand());

        return toDTO(equipmentBrandRepository.save(equipmentBrandEntity));
    }

    public void deleteBrandById(Long id) {
        equipmentBrandRepository.deleteById(id);
    }
}
