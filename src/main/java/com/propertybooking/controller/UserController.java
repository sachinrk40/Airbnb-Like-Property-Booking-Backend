package com.propertybooking.controller;

import com.propertybooking.dto.request.UserRequestDto;
import com.propertybooking.dto.response.ApiResponse;
import com.propertybooking.dto.response.UserResponseDto;
import com.propertybooking.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "User Management", description = "APIs for user creation, login, and profile management")
public class UserController {

    private final UserService userService;

    @PostMapping
    @Operation(summary = "Create new user", description = "Create a new user account with Host or Guest role")
    public ApiResponse<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto request) {

        return ApiResponse.<UserResponseDto>builder()
                .success(true)
                .message("User created successfully")
                .data(userService.createUser(request))
                .build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieve user details by user ID")
    public ApiResponse<UserResponseDto> getUserById(@PathVariable Long id) {

        return ApiResponse.<UserResponseDto>builder()
                .success(true)
                .message("User retrieved successfully By ID")
                .data(userService.getUserById(id))
                .build();
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get user by email", description = "Retrieve user details by email address")
    public ApiResponse<UserResponseDto> getUserByEmail(@PathVariable String email) {

        return ApiResponse.<UserResponseDto>builder()
                .success(true)
                .message("User retrieved successfully By Email")
                .data(userService.getUserByEmail(email))
                .build();
    }

    @GetMapping
    @Operation(summary = "Get all users", description = "Retrieve all registered users")
    public ApiResponse<List<UserResponseDto>> getAllUsers() {

        return ApiResponse.<List<UserResponseDto>>builder()
                .success(true)
                .message("All users retrieved successfully")
                .data(userService.getAllUsers())
                .build();
    }

    @GetMapping("/hosts")
    @Operation(summary = "Get All Hosts", description = "Retrieve Hosts")
    public ApiResponse<List<UserResponseDto>> getHosts() {

        return ApiResponse.<List<UserResponseDto>>builder()
                .success(true)
                .message("Hosts retrieved successfully")
                .data(userService.getHosts())
                .build();
    }

    @GetMapping("/guests")
    @Operation(summary = "Get All Guests", description = "Retrieve Guests")
    public ApiResponse<List<UserResponseDto>> getGuests() {

        return ApiResponse.<List<UserResponseDto>>builder()
                .success(true)
                .message("Guests retrieved successfully")
                .data(userService.getGuests())
                .build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update User", description = "Update existing user profile information")
    public ApiResponse<UserResponseDto> updateUser(@PathVariable Long id,
                                                   @Valid @RequestBody UserRequestDto request) {

        return ApiResponse.<UserResponseDto>builder()
                .success(true)
                .message("User updated successfully")
                .data(userService.updateUser(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete User", description = "Delete a user account")
    public ApiResponse<String> deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return ApiResponse.<String>builder()
                .success(true)
                .message("User deleted successfully")
                .data("Deleted")
                .build();
    }


}