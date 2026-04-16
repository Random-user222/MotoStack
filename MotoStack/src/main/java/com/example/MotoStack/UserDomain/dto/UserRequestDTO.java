package com.example.MotoStack.UserDomain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


public record UserRequestDTO(
        @NotBlank
        @Size(max = 15, message = "First name too long!")
        @Pattern(regexp = "^[a-zA-Z\\s]*$", message = "Invalid characters found!")
        String firstName,

        @NotBlank
        @Size(max = 15, message = "Last name too long!")
        @Pattern(regexp = "^[a-zA-Z\\s]*$", message = "Invalid characters found!")
        String lastName,

        @NotBlank
        @Pattern(regexp = "^[A-Za-z0-9._%+-]+@(gmail\\.com|yahoo\\.com|email\\.com)$",
                message = "The email should contain @ and a real domain!")
        String email,

        @NotBlank
        @Size(min = 5, message = "Password too short!")
        @Size(max = 25, message = "Password too long!")
        String password,

        @NotBlank
        @Pattern(regexp = "^[0-9]{10}$", message = "No characters are allowed and the phone number field should have 10 digits!")
        String phoneNumber,

        @NotBlank
        String country,

        @NotBlank
        String city,

        @NotBlank
        String address) {
}
