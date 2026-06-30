package com.john.study.jops_app.features.auth.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@ToString
public class UserDto {

    private UUID userId;
    private String name;
    private String email;
    private String mobileNumber;
    private String roles;
    private Instant createdAt;

}