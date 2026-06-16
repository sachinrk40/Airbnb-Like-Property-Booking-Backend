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
public class BookingRequestDto {        // DTO for booking creation requests

    @NotNull(message = "Property ID required")
    private Long propertyId;

    @NotNull(message = "Guest ID required")
    private Long guestId;

    @NotNull(message = "Start Date is required")
    @FutureOrPresent
    private LocalDate startDate;

    @NotNull(message = "End Date is required")
    @FutureOrPresent
    private LocalDate endDate;

}