package com.wep.job.payload;

import com.wep.job.domain.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class SignupRequest {
    @NotBlank(message = "FullName is madatory")
    private String fullName;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Password is mandatory")
    private String password;

    private String phone;

    @NotNull(message = "UserRole is Mandatory")
    private UserRole role;
}
