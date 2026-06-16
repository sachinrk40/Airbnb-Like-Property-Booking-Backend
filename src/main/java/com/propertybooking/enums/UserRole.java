package com.propertybooking.enums;

import lombok.Getter;

@Getter
public enum UserRole {

    HOST("Host - Property owner"),
    GUEST("Guest - Property renter"),
    ;

    private final String description;

    UserRole(String description) {
        this.description = description;
    }

}
