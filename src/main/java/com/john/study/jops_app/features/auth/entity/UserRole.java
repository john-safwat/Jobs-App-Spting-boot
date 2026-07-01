package com.john.study.jops_app.features.auth.entity;

import lombok.Getter;

@Getter
public enum UserRole{
    USER("ROLE_USER"),
    ADMIN("ROLE_ADMIN"),
    SUPER_ADMIN("ROLE_SUPER_ADMIN");

    private final String role;

    UserRole(String role){
        this.role= role;
    }
}
