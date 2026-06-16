package com.propertybooking.mapper;

import com.propertybooking.dto.request.UserRequestDto;
import com.propertybooking.dto.response.UserResponseDto;
import com.propertybooking.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // UserRequest TO UserEntity
    public User toEntity(UserRequestDto request) {
        if (request == null) return null;

        return User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .role(request.getRole())
                .build();
    }

    // UserEntity TO UserResponse
    public UserResponseDto toResponse(User entity) {
        if (entity == null) return null;

        return UserResponseDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .role(entity.getRole())
                .build();
    }

}