package com.example.MotoStack.MotorcyclesDomain.service;

import com.example.MotoStack.MotorcyclesDomain.dto.modelDto.ModelRequestDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.modelDto.ModelResponseDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.modelDto.ModelUpdateDTO;
import com.example.MotoStack.MotorcyclesDomain.entity.BrandEntity;
import com.example.MotoStack.MotorcyclesDomain.entity.ModelEntity;
import com.example.MotoStack.MotorcyclesDomain.repository.BrandRepository;
import com.example.MotoStack.MotorcyclesDomain.repository.ModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModelServiceImpl implements ModelService {

    private final ModelRepository modelRepository;
    private final BrandRepository brandRepository;

    public ModelServiceImpl(ModelRepository modelRepository, BrandRepository brandRepository) {
        this.modelRepository = modelRepository;
        this.brandRepository = brandRepository;
    }

   public ModelResponseDTO createModel(ModelRequestDTO modelRequestDTO) {
       BrandEntity brandEntity = brandRepository.findById(modelRequestDTO.brandId())
               .orElseThrow(() -> new RuntimeException("Brand not found"));

       ModelEntity modelEntity = new ModelEntity(
               null,
               modelRequestDTO.model(),
               brandEntity,
               modelRequestDTO.year(),
               modelRequestDTO.price(),
               modelRequestDTO.horsePower(),
               modelRequestDTO.capacity(),
               modelRequestDTO.color(),
               0,
               modelRequestDTO.stock()
       );
       return toDTO(modelRepository.save(modelEntity));
   }

   public ModelResponseDTO getModelById(Long id) {
        return  toDTO
                (modelRepository.findById(id).orElseThrow(() -> new RuntimeException("Model not found")));
   }

   public List<ModelResponseDTO> getAllModels() {
        return modelRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
   }

   public ModelResponseDTO updateModel(Long id, ModelUpdateDTO modelUpdateDTO) {
        ModelEntity modelEntity = modelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Model not found"));

        modelEntity.setModel(modelUpdateDTO.model());
        modelEntity.setYear(modelUpdateDTO.year());
        modelEntity.setPrice(modelUpdateDTO.price());
        modelEntity.setHorsePower(modelUpdateDTO.horsePower());
        modelEntity.setCapacity(modelUpdateDTO.capacity());
        modelEntity.setColor(modelUpdateDTO.color());
        modelEntity.setStock(modelUpdateDTO.stock());

        return toDTO(modelRepository.save(modelEntity));
   }

   public void deleteModelById(Long id) {
        ModelEntity modelEntity = modelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Model not found"));
        modelRepository.delete(modelEntity);
   }
}
