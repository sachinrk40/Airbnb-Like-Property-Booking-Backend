package com.propertybooking.controller;

import com.propertybooking.dto.request.PropertyAvailabilityRequestDto;
import com.propertybooking.dto.response.ApiResponse;
import com.propertybooking.dto.response.PropertyAvailabilityResponseDto;
import com.propertybooking.service.PropertyAvailabilityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/availability")
@RequiredArgsConstructor
@Tag(name = "Property Availability Management", description = "APIs for managing property availability and date ranges")
public class PropertyAvailabilityController {

    private final PropertyAvailabilityService availabilityService;

    @PostMapping
    @Operation(summary = "Create property availability", description = "Create a new property availability")
    public ApiResponse<PropertyAvailabilityResponseDto> create(
            @Valid @RequestBody PropertyAvailabilityRequestDto request) {

        return ApiResponse.<PropertyAvailabilityResponseDto>builder()
                .success(true)
                .message("Availability created successfully")
                .data(availabilityService.createAvailability(request))
                .build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get availability by ID", description = "Retrieve availability details by ID")
    public ApiResponse<PropertyAvailabilityResponseDto> getById(@PathVariable Long id) {

        return ApiResponse.<PropertyAvailabilityResponseDto>builder()
                .success(true)
                .message("Availability retrieved successfully")
                .data(availabilityService.getAvailabilityById(id))
                .build();
    }

    @GetMapping("/property/{propertyId}")
    @Operation(summary = "Get availability by property ID", description = "Retrieve all availability records for a property")
    public ApiResponse<List<PropertyAvailabilityResponseDto>> getByProperty(@PathVariable Long propertyId) {

        return ApiResponse.<List<PropertyAvailabilityResponseDto>>builder()
                .success(true)
                .message("Availability retrieved successfully")
                .data(availabilityService.getAvailabilityByProperty(propertyId))
                .build();
    }

    @GetMapping
    @Operation(summary = "Get all available properties", description = "Retrieve all available properties")
    public ApiResponse<List<PropertyAvailabilityResponseDto>> getAllAvailability() {

        return ApiResponse.<List<PropertyAvailabilityResponseDto>>builder()
                .success(true)
                .message("All available properties retrieved successfully")
                .data(availabilityService.getAllAvailability())
                .build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update availability", description = "Update existing property availability details")
    public ApiResponse<PropertyAvailabilityResponseDto> update(@PathVariable Long id,
                                                               @Valid @RequestBody PropertyAvailabilityRequestDto request) {

        return ApiResponse.<PropertyAvailabilityResponseDto>builder()
                .success(true)
                .message("Availability updated successfully")
                .data(availabilityService.updateAvailability(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete availability", description = "Delete an availability record")
    public ApiResponse<String> delete(@PathVariable Long id) {

        availabilityService.deleteAvailability(id);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Availability deleted successfully")
                .data("Deleted")
                .build();
    }

}