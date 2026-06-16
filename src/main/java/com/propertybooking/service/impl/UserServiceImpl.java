package com.propertybooking.service.impl;

import com.propertybooking.dto.request.UserRequestDto;
import com.propertybooking.dto.response.UserResponseDto;
import com.propertybooking.entity.User;
import com.propertybooking.enums.UserRole;
import com.propertybooking.exception.DuplicateResourceException;
import com.propertybooking.exception.ResourceNotFoundException;
import com.propertybooking.mapper.UserMapper;
import com.propertybooking.repository.UserRepository;
import com.propertybooking.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // CREATE USER
    @Override
    public UserResponseDto createUser(UserRequestDto request) {
        log.info("Creating new user with email: {}", request.getEmail());


        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("User registration failed - email already exists: {}", request.getEmail());
            throw new DuplicateResourceException("Email already exists: " + request.getEmail());
        }

        User user = userMapper.toEntity(request);
        User savedUser = userRepository.save(user);

        log.info("User created successfully with ID: {}", savedUser.getId());
        return userMapper.toResponse(savedUser);
    }

    // GET USER BY ID
    @Override
    @Transactional(readOnly = true)
    public UserResponseDto getUserById(Long userId) {
        log.info("Fetching user with ID: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        return userMapper.toResponse(user);
    }

    // GET USER BY EMAIL
    @Override
    @Transactional(readOnly = true)
    public UserResponseDto getUserByEmail(String email) {
        log.info("Fetching user with email: {}", email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        return userMapper.toResponse(user);
    }

    // GET ALL USERS
    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDto> getAllUsers() {
        log.info("Fetching all users");

        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    // GET HOSTS
    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDto> getHosts() {
        log.info("Fetching hosts");

        return userRepository.findByRole(UserRole.HOST)
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    // GET GUESTS
    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDto> getGuests() {
        log.info("Fetching guests");

        return userRepository.findByRole(UserRole.GUEST)
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    // UPDATE USER
    @Override
    public UserResponseDto updateUser(Long userId, UserRequestDto request) {
        log.info("Updating user with ID: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        // Email uniqueness validation
        if (!user.getEmail().equalsIgnoreCase(request.getEmail())) {

            if (userRepository.existsByEmail(request.getEmail())) {
                throw new DuplicateResourceException("Email already exists: " + request.getEmail());
            }
        }

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());

        User updatedUser = userRepository.save(user);

        log.info("User updated successfully with ID: {}", updatedUser.getId());
        return userMapper.toResponse(updatedUser);
    }

    // DELETE USER
    @Override
    public void deleteUser(Long userId) {
        log.info("Deleting user with ID: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        userRepository.delete(user);
        log.info("User deleted successfully with ID: {}", userId);
    }

}