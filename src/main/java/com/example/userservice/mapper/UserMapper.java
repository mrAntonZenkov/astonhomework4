package com.example.userservice.mapper;

import com.example.userservice.dto.UserCreateDto;
import com.example.userservice.dto.UserResponseDto;
import com.example.userservice.dto.UserUpdateDto;
import com.example.userservice.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponseDto toResponseDto(User user) {
        if (user == null) return null;
        return new UserResponseDto(user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge(),
                user.getCreatedAt());
    }

    public User toEntity(UserCreateDto dto) {
        if (dto == null) return null;
        User user = new User();
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setAge(dto.age());
        return user;
    }

    public void applyUpdates(UserUpdateDto dto, User user) {
        if (dto == null || user == null) return;
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setAge(dto.age());
    }
}
