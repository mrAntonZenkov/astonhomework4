package com.example.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserCreateDto(
        @NotBlank(message = "Name cannot be blank") String name,
        @Email(message = "Invalid email format") String email,
        @NotNull @Min(value = 1, message = "Age must be positive") Integer age
) {
}
