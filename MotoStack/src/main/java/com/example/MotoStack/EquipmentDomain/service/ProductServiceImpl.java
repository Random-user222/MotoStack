package com.example.MotoStack.EquipmentDomain.service;

import com.example.MotoStack.EquipmentDomain.dto.productDto.ProductRequestDTO;
import com.example.MotoStack.EquipmentDomain.dto.productDto.ProductResponseDTO;
import com.example.MotoStack.EquipmentDomain.dto.productDto.ProductUpdateDTO;
import com.example.MotoStack.EquipmentDomain.entity.EquipmentBrandEntity;
import com.example.MotoStack.EquipmentDomain.entity.ProductEntity;
import com.example.MotoStack.EquipmentDomain.repository.EquipmentBrandRepository;
import com.example.MotoStack.EquipmentDomain.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final EquipmentBrandRepository equipmentBrandRepository;

    public ProductServiceImpl(ProductRepository productRepository, EquipmentBrandRepository equipmentBrandRepository) {
        this.productRepository = productRepository;
        this.equipmentBrandRepository = equipmentBrandRepository;
    }

    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
        EquipmentBrandEntity equipmentBrandEntity = equipmentBrandRepository.findById(productRequestDTO.brandId())
                .orElseThrow(() -> new RuntimeException("Brand not found!"));

        ProductEntity productEntity = new ProductEntity(
                null,
                productRequestDTO.productName(),
                equipmentBrandEntity,
                productRequestDTO.material(),
                productRequestDTO.typeEquipment(),
                productRequestDTO.price(),
                0
        );
        return toDTO(productRepository.save(productEntity));
    }

    public ProductResponseDTO getProductById(Long id) {
        return toDTO(productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found!")));
    }

    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public ProductResponseDTO updateProduct(Long id, ProductUpdateDTO productUpdateDTO) {
        ProductEntity productEntity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found!"));

        productEntity.setProductName(productUpdateDTO.productName());
        productEntity.setMaterial(productUpdateDTO.material());
        productEntity.setTypeEquipment(productUpdateDTO.typeEquipment());
        productEntity.setPrice(productUpdateDTO.price());

        return toDTO(productRepository.save(productEntity));
    }

    public void deleteProductById(Long id) {
        ProductEntity productEntity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found!"));
        productRepository.delete(productEntity);
    }
}
