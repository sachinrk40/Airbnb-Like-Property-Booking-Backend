package com.propertybooking.enums;

import lombok.Getter;

@Getter
public enum BookingStatus {

    REQUESTED("Booking request initiated"),
    CONFIRMED("Booking confirmed by host"),
    CANCELLED("Booking cancelled"),
    COMPLETED("Booking completed after stay");

    private final String description;

    BookingStatus(String description) {
        this.description = description;
    }

}
