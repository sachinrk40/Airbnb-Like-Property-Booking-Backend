package com.propertybooking.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyStatsResponseDto {

    private Long propertyId;

    private Long totalBookings;

    private Long confirmedBookings;

    private Long cancelledBookings;

    private Double averageRating;

    private BigDecimal totalRevenue;

}
