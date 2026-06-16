package com.propertybooking.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyAvailabilityRequestDto {       // DTO for property availability requests

    @NotNull(message = "Property ID is required")
    private Long propertyId;

    @NotNull(message = "Available From date is required")
    @FutureOrPresent
    private LocalDate availableFrom;

    @NotNull(message = "Available To date is required")
    @FutureOrPresent
    private LocalDate availableTo;

}