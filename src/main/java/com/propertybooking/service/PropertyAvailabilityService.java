package com.propertybooking.service;

import com.propertybooking.dto.request.PropertyAvailabilityRequestDto;
import com.propertybooking.dto.response.PropertyAvailabilityResponseDto;

import java.util.List;

public interface PropertyAvailabilityService {

    PropertyAvailabilityResponseDto createAvailability(PropertyAvailabilityRequestDto request);

    PropertyAvailabilityResponseDto getAvailabilityById(Long availabilityId);

    List<PropertyAvailabilityResponseDto> getAvailabilityByProperty(Long propertyId);

    List<PropertyAvailabilityResponseDto> getAllAvailability();

    PropertyAvailabilityResponseDto updateAvailability(Long availabilityId,
                                                       PropertyAvailabilityRequestDto request);

    void deleteAvailability(Long availabilityId);

}