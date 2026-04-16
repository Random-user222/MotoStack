package com.example.MotoStack.MotorcyclesDomain.controller;

import com.example.MotoStack.MotorcyclesDomain.dto.modelDto.ModelRequestDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.modelDto.ModelResponseDTO;
import com.example.MotoStack.MotorcyclesDomain.dto.modelDto.ModelUpdateDTO;
import com.example.MotoStack.MotorcyclesDomain.service.ModelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/brands/{brandId}/models")
@RequiredArgsConstructor
public class ModelController {

    private final ModelService modelService;

    @PostMapping
    public ModelResponseDTO createModel(@Valid @RequestBody ModelRequestDTO modelRequestDTO) {
        return modelService.createModel(modelRequestDTO);
    }

    @GetMapping("/{id}")
    public ModelResponseDTO getModelById(@PathVariable Long id) {
        return modelService.getModelById(id);
    }

    @GetMapping
    public List<ModelResponseDTO> getAllModels() {
        return modelService.getAllModels();
    }

    @PutMapping("/{id}")
    public ModelResponseDTO updateModel(@PathVariable Long id, @Valid @RequestBody ModelUpdateDTO modelUpdateDTO) {
        return modelService.updateModel(id, modelUpdateDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteModel(@PathVariable Long id) {
        modelService.deleteModelById(id);
    }
}
