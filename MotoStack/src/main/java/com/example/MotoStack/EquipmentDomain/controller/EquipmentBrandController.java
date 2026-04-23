package com.example.MotoStack.EquipmentDomain.controller;

import com.example.MotoStack.EquipmentDomain.dto.brandDto.EquipmentBrandRequestDTO;
import com.example.MotoStack.EquipmentDomain.dto.brandDto.EquipmentBrandResponseDTO;
import com.example.MotoStack.EquipmentDomain.dto.brandDto.EquipmentBrandUpdateDTO;
import com.example.MotoStack.EquipmentDomain.service.EquipmentBrandService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/equipment/brands")
@RequiredArgsConstructor
public class EquipmentBrandController {

    private final EquipmentBrandService equipmentBrandService;

    @PostMapping
    public EquipmentBrandResponseDTO createBrand(@Valid @RequestBody EquipmentBrandRequestDTO equipmentBrandRequestDTO) {
        return equipmentBrandService.createBrand(equipmentBrandRequestDTO);
    }

    @GetMapping("/{id}")
    public EquipmentBrandResponseDTO getBrandById(@PathVariable Long id) {
        return equipmentBrandService.getBrandById(id);
    }

    @GetMapping
    public List<EquipmentBrandResponseDTO> getAllBrands() {
        return equipmentBrandService.getAllBrands();
    }

    @PutMapping("/{id}")
    public EquipmentBrandResponseDTO updateBrand(@PathVariable Long id, @Valid @RequestBody EquipmentBrandUpdateDTO equipmentBrandUpdateDTO) {
        return equipmentBrandService.updateBrand(id, equipmentBrandUpdateDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteBrand(@PathVariable Long id) {
        equipmentBrandService.deleteBrandById(id);
    }
}
