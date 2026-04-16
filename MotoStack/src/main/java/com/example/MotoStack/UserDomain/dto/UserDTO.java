package com.example.MotoStack.UserDomain.dto;

public record UserDTO (Long id,
                       String firstName,
                       String lastName,
                       String email,
                       String phoneNumber,
                       String country,
                       String city,
                       String address) { }
