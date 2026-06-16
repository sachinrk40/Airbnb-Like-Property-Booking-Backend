package com.propertybooking.controller;

import com.propertybooking.dto.request.PropertyRequestDto;
import com.propertybooking.dto.response.ApiResponse;
import com.propertybooking.dto.response.PopularPropertyResponseDto;
import com.propertybooking.dto.response.PropertyResponseDto;
import com.propertybooking.service.PropertyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
@Tag(name = "Property Management", description = "APIs for property listing, search, and management")
public class PropertyController {

    private final PropertyService propertyService;

    @PostMapping
    @Operation(summary = "Create property", description = "Create a new property listing")
    public ApiResponse<PropertyResponseDto> createProperty(@Valid @RequestBody PropertyRequestDto request) {

        return ApiResponse.<PropertyResponseDto>builder()
                .success(true)
                .message("Property created successfully")
                .data(propertyService.createProperty(request))
                .build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get property details", description = "Retrieve property details by property ID")
    public ApiResponse<PropertyResponseDto> getProperty(@PathVariable Long id) {

        return ApiResponse.<PropertyResponseDto>builder()
                .success(true)
                .message("Property retrieved successfully")
                .data(propertyService.getPropertyById(id))
                .build();
    }

    @GetMapping("/host/{hostId}")
    @Operation(summary = "Get properties by host", description = "Get all properties listed by a specific host")
    public ApiResponse<List<PropertyResponseDto>> getPropertiesByHost(@PathVariable Long hostId) {

        return ApiResponse.<List<PropertyResponseDto>>builder()
                .success(true)
                .message("Host properties retrieved successfully")
                .data(propertyService.getPropertiesByHost(hostId))
                .build();
    }

    @GetMapping
    @Operation(summary = "Get all properties", description = "Retrieve all properties")
    public ApiResponse<List<PropertyResponseDto>> getAllProperties() {

        return ApiResponse.<List<PropertyResponseDto>>builder()
                .success(true)
                .message("Properties retrieved successfully")
                .data(propertyService.getAllProperties())
                .build();
    }

    @GetMapping("/location")
    @Operation(summary = "Search by location", description = "Search properties by location with pagination")
    public Page<PropertyResponseDto> searchByLocation(@RequestParam String location,
                                                      @RequestParam(defaultValue = "0") int page,
                                                      @RequestParam(defaultValue = "10") int size) {

        return propertyService.searchByLocation(location, page, size);
    }

    @GetMapping("/price")
    @Operation(summary = "Search by price range", description = "Search properties by minimum and maximum price per night")
    public Page<PropertyResponseDto> filterByPriceRange(@RequestParam BigDecimal minPrice,
                                                        @RequestParam BigDecimal maxPrice,
                                                        @RequestParam(defaultValue = "0") int page,
                                                        @RequestParam(defaultValue = "10") int size) {
        return propertyService.filterByPriceRange(minPrice, maxPrice, page, size);
    }

    @GetMapping("/search")
    @Operation(summary = "Search properties", description = "Search properties by location and price range combined")
    public Page<PropertyResponseDto> searchProperties(@RequestParam String location,
                                                      @RequestParam BigDecimal minPrice,
                                                      @RequestParam BigDecimal maxPrice,
                                                      @RequestParam(defaultValue = "0") int page,
                                                      @RequestParam(defaultValue = "10") int size) {

        return propertyService.searchProperties(location, minPrice, maxPrice, page, size);
    }

    @GetMapping("/popular")
    @Operation(summary = "Get popular properties", description = "Retrieve the popular property details")
    public ApiResponse<List<PopularPropertyResponseDto>> getPopularProperties() {

        return ApiResponse.<List<PopularPropertyResponseDto>>builder()
                .success(true)
                .message("Popular properties retrieved successfully")
                .data(propertyService.getPopularProperties())
                .build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update property", description = "Update existing property details")
    public ApiResponse<PropertyResponseDto> updateProperty(@PathVariable Long id,
                                                           @Valid @RequestBody PropertyRequestDto request) {

        return ApiResponse.<PropertyResponseDto>builder()
                .success(true)
                .message("Property updated successfully")
                .data(propertyService.updateProperty(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete property", description = "Delete a property listing")
    public ApiResponse<String> deleteProperty(@PathVariable Long id) {

        propertyService.deleteProperty(id);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Property deleted successfully")
                .data("Deleted")
                .build();
    }

}