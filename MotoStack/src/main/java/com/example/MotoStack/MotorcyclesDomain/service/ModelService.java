package com.example.MotoStack.MotorcyclesDomain.service;

import com.example.MotoStack.MotorcyclesDomain.dto.modelDto.ModelRequestDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.modelDto.ModelResponseDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.modelDto.ModelUpdateDTO;
import com.example.MotoStack.MotorcyclesDomain.entity.BrandEntity;
import com.example.MotoStack.MotorcyclesDomain.entity.ModelEntity;

import java.util.List;

public interface ModelService {
    ModelResponseDTO createModel(ModelRequestDTO modelRequestDTO);
    ModelResponseDTO getModelById(Long id);
    List<ModelResponseDTO> getAllModels();
    ModelResponseDTO updateModel(Long id, ModelUpdateDTO modelUpdateDTO);
    void deleteModelById(Long id);

    public default ModelResponseDTO toDTO(ModelEntity modelEntity) {
        return new ModelResponseDTO(
                modelEntity.getId(),
                modelEntity.getModel(),
                modelEntity.getMotorcyclesBrand().getMotorcyclesBrand(),
                modelEntity.getYear(),
                modelEntity.getPrice(),
                modelEntity.getHorsePower(),
                modelEntity.getCapacity(),
                modelEntity.getColor(),
                modelEntity.getSoldQuantity(),
                modelEntity.getStock()
        );
    }
}
