package com.example.MotoStack.MotorcyclesDomain.service;

import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandRequestDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.brandDto.BrandResponseDTO;
import com.example.MotoStack.MotorcyclesDomain.entity.BrandEntity;
import com.example.MotoStack.MotorcyclesDomain.repository.BrandRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class BrandServiceImplTest {

    @Mock
    private BrandRepository brandRepository;

    @InjectMocks
    private BrandServiceImpl brandService;

    @Test
    void saveBrandTest() {
        // 1. Arrange: Pregătim Request-ul (ce vine de la user)
        BrandRequestDTO request = new BrandRequestDTO("Yamaha");

        // 2. Pregătim Entitatea (ce salvează Repository-ul)
        BrandEntity entity = new BrandEntity();
        entity.setId(1L);
        entity.setMotorcyclesBrand("Yamaha");

        // 3. Definim comportamentul Mock-ului
        // Când se apelează save cu orice BrandEntity, returnăm entitatea noastră cu ID
        when(brandRepository.save(any(BrandEntity.class))).thenReturn(entity);

        // 4. Act: Apelăm metoda din Service
        // Presupunem că metoda ta se numește saveBrand și primește RequestDTO
        BrandResponseDTO response = brandService.createBrand(request);

        // 5. Assert: Verificăm dacă rezultatul e corect
        assertNotNull(response);
        assertEquals("Yamaha", response.brandName());
        verify(brandRepository, times(1)).save(any(BrandEntity.class));
    }

    @Test
    @DisplayName("Should throw exception when brand ID does not exist")
    void getBrandByIdNotFoundTest() {
        // Arrange: Spunem mock-ului să returneze un Optional gol (ca și cum nu a găsit nimic)
        Long nonexistentId = 99L;
        when(brandRepository.findById(nonexistentId)).thenReturn(Optional.empty());

        // Act & Assert: Verificăm dacă aruncă excepția așteptată
        // Înlocuiește 'ResourceNotFoundException' cu excepția pe care o folosești tu
        assertThrows(RuntimeException.class, () -> {
            brandService.getBrandById(nonexistentId);
        });

        // Verificăm că repository-ul a fost întrebat, dar nu s-a mers mai departe
        verify(brandRepository, times(1)).findById(nonexistentId);
    }

    @Test
    @DisplayName("Should throw exception when brand name already exists")
    void saveBrandDuplicateNameTest() {
        // Arrange
        BrandRequestDTO request = new BrandRequestDTO("Yamaha");

        // Simulăm că metoda de verificare din repository găsește deja un brand cu acest nume
        when(brandRepository.findByMotorcyclesBrand("Yamaha")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            brandService.createBrand(request);
        });

        // Verificăm că save() NU a fost niciodată apelat (pentru că a crăpat la validare)
        verify(brandRepository, never()).save(any(BrandEntity.class));
    }
}