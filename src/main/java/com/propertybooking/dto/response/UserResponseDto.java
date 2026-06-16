package com.propertybooking.dto.response;

import com.propertybooking.enums.UserRole;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDto {      // DTO for user response data

    private Long id;
    private String name;
    private String email;
    private UserRole role;

}