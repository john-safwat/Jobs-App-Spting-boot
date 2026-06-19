package com.john.study.jops_app.features.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record LoginRequestDto (
        @NotBlank(message = "User Name Can't be empty")
        @Pattern(regexp = "^[a-zA-Z0-9_-]{3,16}$" , message = "Invalid User Name")
        String name ,
        @NotBlank(message = "Password Can't be empty")
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$" , message = "Invalid Password")
        String password
){
}
