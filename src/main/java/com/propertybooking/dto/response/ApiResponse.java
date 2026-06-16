package com.propertybooking.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {       // Generic API response wrapper for all API endpoints

    private boolean success;

    private String message;

    private T data;

}