package com.john.study.jops_app.features.auth.dto;

public record LoginResponseDto(
        UserDto user,
        String token,
        String refreshToken
) {
}
