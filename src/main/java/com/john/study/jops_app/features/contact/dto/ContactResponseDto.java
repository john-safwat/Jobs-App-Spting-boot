package com.john.study.jops_app.features.contact.dto;

import com.john.study.jops_app.features.contact.entity.ContactStatus;
import com.john.study.jops_app.features.contact.entity.ContactUserType;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

/**
 * DTO for {@link com.john.study.jops_app.features.contact.entity.Contact}
 */
public record ContactResponseDto(UUID id, String userName, String email, String reason, String message,
                                 ContactStatus status, ContactUserType userType) implements Serializable {
}