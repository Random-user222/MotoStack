package com.example.MotoStack.UserDomain.service;

import com.example.MotoStack.UserDomain.dto.UserRequestDTO;
import com.example.MotoStack.UserDomain.dto.UserResponseDTO;
import com.example.MotoStack.UserDomain.dto.UserUpdateDTO;
import com.example.MotoStack.UserDomain.entity.UserEntity;
import com.example.MotoStack.UserDomain.repository.UserRepository;
import com.example.MotoStack.UserDomain.userExceptions.UserAlreadyExistException;
import com.example.MotoStack.UserDomain.userExceptions.UserNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        userRepository.findByEmail(userRequestDTO.email())
                .ifPresent(userEntity -> {throw new UserAlreadyExistException(userEntity.getEmail()); });

        UserEntity userEntity = new UserEntity(
                null,
                userRequestDTO.firstName(),
                userRequestDTO.lastName(),
                userRequestDTO.email(),
                userRequestDTO.password(),
                userRequestDTO.phoneNumber(),
                userRequestDTO.country(),
                userRequestDTO.city(),
                userRequestDTO.address(),
                0
        );
        return toDTO(userRepository.save(userEntity));
    }

    public UserResponseDTO getUserById(Long id) {
        return toDTO(
                userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User with id " + id + " not found!"))
        );
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public UserResponseDTO updateUser (Long id, UserUpdateDTO userUpdateDTO) {
        UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User with id " + id + " not found!"));

        userEntity.setFirstName(userUpdateDTO.firstName());
        userEntity.setLastName(userUpdateDTO.lastName());
        userEntity.setEmail(userUpdateDTO.email());
        userEntity.setPhoneNumber(userUpdateDTO.phoneNumber());
        userEntity.setCountry(userUpdateDTO.country());
        userEntity.setCity(userUpdateDTO.city());
        userEntity.setAddress(userUpdateDTO.address());

        return toDTO(userRepository.save(userEntity));
    }

    public void deleteUser (Long id) {
        UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User with id " + id + " not found!"));
        userRepository.delete(userEntity);
    }

    public Integer getTotalItemsBought(Long userId) {
        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id " + userId + " not found!"));

        return userEntity.getItemsBought();
    }
}
