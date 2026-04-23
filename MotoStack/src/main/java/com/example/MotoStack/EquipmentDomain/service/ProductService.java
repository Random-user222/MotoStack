package com.example.MotoStack.EquipmentDomain.service;

import com.example.MotoStack.EquipmentDomain.dto.productDto.ProductRequestDTO;
import com.example.MotoStack.EquipmentDomain.dto.productDto.ProductResponseDTO;
import com.example.MotoStack.EquipmentDomain.dto.productDto.ProductUpdateDTO;
import com.example.MotoStack.EquipmentDomain.entity.ProductEntity;

import java.util.List;

public interface ProductService {
    ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO);
    ProductResponseDTO getProductById(Long id);
    List<ProductResponseDTO> getAllProducts();
    ProductResponseDTO updateProduct(Long id, ProductUpdateDTO productUpdateDTO);
    void deleteProductById(Long id);

    public default ProductResponseDTO toDTO(ProductEntity productEntity) {
        return new ProductResponseDTO(
                productEntity.getId(),
                productEntity.getProductName(),
                productEntity.getEquipmentBrand().getEquipmentBrand(),
                productEntity.getMaterial(),
                productEntity.getTypeEquipment(),
                productEntity.getPrice(),
                productEntity.getQuantity()
        );
    }
}
