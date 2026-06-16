package com.propertybooking.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyAvailabilityResponseDto {      // DTO for property availability response data

    private Long id;
    private Long propertyId;
    private LocalDate availableFrom;
    private LocalDate availableTo;

}