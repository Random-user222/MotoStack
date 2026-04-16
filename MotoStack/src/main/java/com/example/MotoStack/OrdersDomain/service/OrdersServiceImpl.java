package com.example.MotoStack.OrdersDomain.service;

import com.example.MotoStack.EquipmentDomain.entity.ProductEntity;
import com.example.MotoStack.EquipmentDomain.repository.ProductRepository;
import com.example.MotoStack.MotorcyclesDomain.entity.ModelEntity;
import com.example.MotoStack.MotorcyclesDomain.repository.ModelRepository;
import com.example.MotoStack.OrdersDomain.StatusOrder;
import com.example.MotoStack.OrdersDomain.dto.OrdersRequestDTO;
import com.example.MotoStack.OrdersDomain.dto.OrdersResponseDTO;
import com.example.MotoStack.OrdersDomain.dto.OrdersUpdateDTO;
import com.example.MotoStack.OrdersDomain.entity.OrdersEntity;
import com.example.MotoStack.OrdersDomain.repository.OrdersRepository;
import com.example.MotoStack.UserDomain.entity.UserEntity;
import com.example.MotoStack.UserDomain.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrdersServiceImpl implements OrdersService {

    private final OrdersRepository ordersRepository;
    private final UserRepository userRepository;
    private final ModelRepository modelRepository;
    private final ProductRepository productRepository;

    public OrdersServiceImpl(OrdersRepository ordersRepository,UserRepository userRepository, ModelRepository modelRepository, ProductRepository productRepository) {
        this.ordersRepository = ordersRepository;
        this.userRepository = userRepository;
        this.modelRepository = modelRepository;
        this.productRepository = productRepository;
    }

    public OrdersResponseDTO placeOrder(OrdersRequestDTO ordersRequestDTO) {
        UserEntity userEntity = userRepository.findById(ordersRequestDTO.userId())
                .orElseThrow(() -> new RuntimeException("User not found!"));

        OrdersEntity ordersEntity = new OrdersEntity();
        ordersEntity.setUser(userEntity);
        ordersEntity.setQuantity(ordersRequestDTO.quantity());
        ordersEntity.setOrderDate(LocalDateTime.now());
        ordersEntity.setStatus(StatusOrder.PENDING);

        if(ordersRequestDTO.modelId() != null) {
            ModelEntity modelEntity = modelRepository.findById(ordersRequestDTO.modelId())
                    .orElseThrow(() -> new RuntimeException("Model not found!"));

            validateAndUpdateModel(modelEntity, ordersRequestDTO.quantity());

            ordersEntity.setModel(modelEntity);
            ordersEntity.setPrice(modelEntity.getPrice() * ordersRequestDTO.quantity());
        } else if (ordersRequestDTO.productId() != null) {
            ProductEntity productEntity = productRepository.findById(ordersRequestDTO.productId())
                    .orElseThrow(() -> new RuntimeException("Product not found!"));

            validateAndUpdateProduct(productEntity, ordersRequestDTO.quantity());
    }else{
            throw new RuntimeException("Model not found!");
        }

        userEntity.setItemsBought(userEntity.getItemsBought() + ordersEntity.getQuantity());
        userRepository.save(userEntity);

        return toDTO(ordersRepository.save(ordersEntity));
    }

    private void validateAndUpdateModel(ModelEntity modelEntity, Integer quantity) {
        if (modelEntity.getStock() < quantity) throw new RuntimeException("Model not enough!");
        modelEntity.setStock(modelEntity.getStock() - quantity);
        modelEntity.setSoldQuantity(modelEntity.getSoldQuantity() + quantity);
        modelRepository.save(modelEntity);
    }

    private void validateAndUpdateProduct(ProductEntity productEntity, Integer quantity) {
        if (productEntity.getQuantity() < quantity) throw new RuntimeException("Product not enough!");
    }

    public List<OrdersResponseDTO> getAllOrders() {
        List<OrdersEntity> ordersEntities = ordersRepository.findAll();
        return ordersEntities.stream()
                .map(this::toDTO)
                .toList();
    }

    public OrdersResponseDTO getOrderById(Long orderId) {
        OrdersEntity ordersEntity = ordersRepository.findByUserId(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found!"));

        return toDTO(ordersEntity);
    }

    public List<OrdersResponseDTO> getUserOrderHistory(Long userId) {
        if (!userRepository.existsById(userId)){
            throw new RuntimeException("User not found!");
        }

        List<OrdersEntity> ordersEntities = ordersRepository.findHistoryOrdersByUserId(userId);
        return ordersEntities.stream()
                .map(this::toDTO)
                .toList();
    }

    public OrdersResponseDTO updateStatus(Long orderId, OrdersUpdateDTO ordersUpdateDTO) {
        OrdersEntity ordersEntity =  ordersRepository.findByUserId(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found!"));

        ordersEntity.setStatus(ordersUpdateDTO.status());

        return toDTO(ordersRepository.save(ordersEntity));
    }
}
