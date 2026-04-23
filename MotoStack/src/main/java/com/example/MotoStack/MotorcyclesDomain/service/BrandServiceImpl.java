package com.example.MotoStack.MotorcyclesDomain.service;

import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandRequestDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandResponseDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandUpdateDTO;
import com.example.MotoStack.MotorcyclesDomain.entity.BrandEntity;
import com.example.MotoStack.MotorcyclesDomain.repository.BrandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;

    public BrandResponseDTO createBrand(BrandRequestDTO brandRequestDTO) {
        brandRepository.findByMotorcyclesBrand(brandRequestDTO.brand())
                .ifPresent(brandEntity -> {throw new RuntimeException("Brand with name " + brandEntity + " already exists");});

        BrandEntity brandEntity = new BrandEntity();
        brandEntity.setMotorcyclesBrand(brandRequestDTO.brand());
        return toDTO(brandRepository.save(brandEntity));
    }

    public BrandResponseDTO getBrandById(Long id) {
        return toDTO(brandRepository.findById(id).orElseThrow(() -> new RuntimeException("Brand with id " + id + " does not exist")));
    }

    public BrandResponseDTO getBrandByName(String brandName) {
        return toDTO(brandRepository.findByMotorcyclesBrand(brandName).orElseThrow(() -> new RuntimeException("Brand with name " + brandName + " does not exist")));
    }

    public List<BrandResponseDTO> getAllBrands(){
        return brandRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public BrandResponseDTO updateBrand(Long id, BrandUpdateDTO brandUpdateDTO) {
        BrandEntity brandEntity = brandRepository.findById(id).orElseThrow(() -> new RuntimeException("Brand with id " + id + " does not exist"));
        brandEntity.setMotorcyclesBrand(brandUpdateDTO.brand());

        return toDTO(brandRepository.save(brandEntity));
    }

    public void deleteBrandById(Long id) {
        brandRepository.deleteById(id);
    }
}
