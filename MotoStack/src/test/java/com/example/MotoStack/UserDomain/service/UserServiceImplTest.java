package com.example.MotoStack.UserDomain.service;

import com.example.MotoStack.UserDomain.dto.UserRequestDTO;
import com.example.MotoStack.UserDomain.dto.UserResponseDTO;
import com.example.MotoStack.UserDomain.entity.UserEntity;
import com.example.MotoStack.UserDomain.repository.UserRepository;
import com.example.MotoStack.UserDomain.userExceptions.UserAlreadyExistException;
import com.example.MotoStack.UserDomain.userExceptions.UserNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private UserRequestDTO userRequest;
    private UserEntity userEntity;

    @BeforeEach
    void setUp() {
        userRequest = new UserRequestDTO(
                "Alex", "Popescu", "alex@moto.com",
                "parola123", "0722111222", "Romania",
                "Bucuresti", "Strada Moto 1"
        );

        userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setFirstName("Alex");
        userEntity.setLastName("Popescu");
        userEntity.setEmail("alex@moto.com");
        userEntity.setPassword("Popescu");
        userEntity.setPhoneNumber("0722111222");
        userEntity.setCountry(null);
        userEntity.setCity(null);
        userEntity.setAddress(null);
    }

    @Test
    void createUser_WhenEmailIsNew_ShouldSaveUser() {
        // GIVEN
        when(userRepository.findByEmail(userRequest.email())).thenReturn(Optional.empty());
        when(userRepository.save(any(UserEntity.class))).thenReturn(userEntity);

        // WHEN
        UserResponseDTO result = userService.createUser(userRequest);

        // THEN
        assertNotNull(result);
        assertEquals("alex@moto.com", result.email());
        verify(userRepository, times(1)).save(any(UserEntity.class));
    }

    @Test
    void createUser_WhenEmailExists_ShouldThrowException() {
        // GIVEN
        when(userRepository.findByEmail(userRequest.email())).thenReturn(Optional.of(userEntity));

        // WHEN & THEN
        assertThrows(UserAlreadyExistException.class, () -> userService.createUser(userRequest));
        verify(userRepository, never()).save(any(UserEntity.class));
    }

    @Test
    void getUserById_WhenUserExists_ShouldReturnUser() {
        // GIVEN
        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));

        // WHEN
        UserResponseDTO result = userService.getUserById(1L);

        // THEN
        assertEquals(1L, result.id());
        assertEquals("Alex", result.firstName());
    }

    @Test
    void getUserById_WhenUserNotFound_ShouldThrowException() {
        // GIVEN
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        // WHEN & THEN
        assertThrows(UserNotFoundException.class, () -> userService.getUserById(99L));
    }

    @Test
    void deleteUser_ShouldCallRepositoryDelete() {
        // GIVEN
        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));

        // WHEN
        userService.deleteUser(1L);

        // THEN
        verify(userRepository, times(1)).delete(userEntity);
    }
}
