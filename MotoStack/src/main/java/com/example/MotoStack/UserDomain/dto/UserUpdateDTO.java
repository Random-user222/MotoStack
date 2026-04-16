package com.example.MotoStack.UserDomain.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserUpdateDTO(
        @Size(max = 15, message = "First name too long!")
        @Pattern(regexp = "^[a-zA-Z\\s]*$", message = "Invalid characters found!")
        String firstName,

        @Size(max = 15, message = "Last name too long!")
        @Pattern(regexp = "^[a-zA-Z\\s]*$", message = "Invalid characters found!")
        String lastName,

        @Pattern(regexp = "^[A-Za-z0-9._%+-]+@(gmail\\.com|yahoo\\.com|email\\.com)$",
                message = "The email should contain @ and a real domain!")
        String email,

        @Pattern(regexp = "^[0-9]{10}$", message = "No characters are allowed and the phone number field should have 10 digits!")
        String phoneNumber,

        String country,
        String city,
        String address) { }
