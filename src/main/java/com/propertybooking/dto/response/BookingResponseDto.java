package com.propertybooking.dto.response;

import com.propertybooking.enums.BookingStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponseDto {       // DTO for booking response data

    private Long id;
    private Long propertyId;
    private Long guestId;

    private LocalDate startDate;
    private LocalDate endDate;

    private BigDecimal totalPrice;

    private BookingStatus status;

}