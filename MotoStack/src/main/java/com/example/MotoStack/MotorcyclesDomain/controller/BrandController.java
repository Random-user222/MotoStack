package com.example.MotoStack.MotorcyclesDomain.controller;

import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandRequestDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandResponseDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandUpdateDTO;
import com.example.MotoStack.MotorcyclesDomain.service.BrandService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/motorcycles/brands")
@RequiredArgsConstructor
public class BrandController {

    private final BrandService brandService;

    @PostMapping
    public BrandResponseDTO createBrand(@Valid @RequestBody BrandRequestDTO brandRequestDTO){
        return brandService.createBrand(brandRequestDTO);
    }

    @GetMapping("/{id}")
    public BrandResponseDTO getBrandById(@PathVariable Long id){
        return brandService.getBrandById(id);
    }

    @GetMapping("/{brandName}")
    public BrandResponseDTO getBrandByName(@PathVariable String brandName){
        return brandService.getBrandByName(brandName);
    }

    @GetMapping
    public List<BrandResponseDTO> getAllBrands(){
        return brandService.getAllBrands();
    }

    @PutMapping("/{id}")
    public BrandResponseDTO updateBrand(@PathVariable Long id, @Valid @RequestBody BrandUpdateDTO brandUpdateDTO){
        return brandService.updateBrand(id, brandUpdateDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteBrand(@PathVariable Long id){
        brandService.deleteBrandById(id);
    }
}
