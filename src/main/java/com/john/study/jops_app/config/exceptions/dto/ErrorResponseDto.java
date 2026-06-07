package com.john.study.jops_app.config.exceptions.dto;

import org.springframework.http.HttpStatus;

import java.time.Instant;

public record ErrorResponseDto(String errorMessage, HttpStatus status, String path, Instant errorTime) {
}
