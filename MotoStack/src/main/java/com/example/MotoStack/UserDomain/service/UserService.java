package com.example.MotoStack.UserDomain.service;

import com.example.MotoStack.UserDomain.dto.UserRequestDTO;
import com.example.MotoStack.UserDomain.dto.UserResponseDTO;
import com.example.MotoStack.UserDomain.dto.UserUpdateDTO;
import com.example.MotoStack.UserDomain.entity.UserEntity;

import java.util.List;

public interface UserService {
    UserResponseDTO createUser(UserRequestDTO userRequestDTO);
    UserResponseDTO getUserById(Long id);
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO updateUser(Long id, UserUpdateDTO userUpdateDTO);
    void deleteUser(Long id);

    public default UserResponseDTO toDTO(UserEntity userEntity) {
        return new UserResponseDTO(
                userEntity.getId(),
                userEntity.getFirstName(),
                userEntity.getLastName(),
                userEntity.getEmail(),
                userEntity.getPhoneNumber(),
                userEntity.getCountry(),
                userEntity.getCity(),
                userEntity.getAddress(),
                userEntity.getItemsBought()
        );
    }
}
