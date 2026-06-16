package com.propertybooking.service;

import com.propertybooking.dto.request.PropertyRequestDto;
import com.propertybooking.dto.response.PopularPropertyResponseDto;
import com.propertybooking.dto.response.PropertyResponseDto;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;

public interface PropertyService {

    PropertyResponseDto createProperty(PropertyRequestDto request);

    PropertyResponseDto getPropertyById(Long propertyId);

    List<PropertyResponseDto> getPropertiesByHost(Long hostId);

    List<PropertyResponseDto> getAllProperties();

    Page<PropertyResponseDto> searchByLocation(String location, int page, int size);

    Page<PropertyResponseDto> filterByPriceRange(BigDecimal minPrice,
                                                 BigDecimal maxPrice,
                                                 int page, int size);

    Page<PropertyResponseDto> searchProperties(String location,
                                               BigDecimal minPrice,
                                               BigDecimal maxPrice,
                                               int page, int size);

    List<PopularPropertyResponseDto> getPopularProperties();

    PropertyResponseDto updateProperty(Long propertyId, PropertyRequestDto request);

    void deleteProperty(Long propertyId);

}