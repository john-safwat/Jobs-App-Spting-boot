package com.john.study.jops_app.features.contact.dto;

import com.john.study.jops_app.features.contact.entity.ContactUserType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.io.Serializable;

/**
 * DTO for {@link com.john.study.jops_app.features.contact.entity.Contact}
 */
public record ContactRequestDto(
        @NotBlank(message = "User Name Can't Be Empty")
        @NotNull(message = "User Name Can't br null")
        String userName,
        @Email(message = "Invalid Email Format")
        @NotBlank(message = "Email Can't Be Empty")
        String email,
        @NotBlank(message = "Reason Can't Be Empty")
        String reason,
        @NotBlank(message = "Message Can't Be Empty")
        String message,
        @Pattern(regexp = "JOP_SEEKER|EMPLOYER|OTHER" , message = "User Type Should be JOP_SEEKER|EMPLOYER|OTHER")
        String userType
) implements Serializable {
}