package com.campuscore.authservice.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    @NotBlank
    private String userID;
//    @NotNull(message = "Semester is required")
//    @Min(value = 1, message = "Semester must be at least 1")
//    @Max(value = 8, message = "Semester must be at most 8")
//    private Integer semester;
//
//    @NotBlank
//    private String department;
}
