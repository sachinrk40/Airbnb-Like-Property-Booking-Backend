package com.propertybooking.service;

import com.propertybooking.dto.request.UserRequestDto;
import com.propertybooking.dto.response.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto createUser(UserRequestDto request);

    UserResponseDto getUserById(Long userId);

    UserResponseDto getUserByEmail(String email);

    List<UserResponseDto> getAllUsers();

    List<UserResponseDto> getHosts();

    List<UserResponseDto> getGuests();

    UserResponseDto updateUser(Long userId, UserRequestDto request);

    void deleteUser(Long userId);

}