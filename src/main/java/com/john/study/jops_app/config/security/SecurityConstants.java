package com.john.study.jops_app.config.security;

import org.springframework.stereotype.Component;

@Component
public class SecurityConstants {

    public String[] publicApis() {
        return new String[]{
                "/v1/auth/login",
                "/v1/auth/register",
                "/api/api-docs",
                "/api-docs", "/api-docs/**", "/swagger-ui.html", "/swagger-ui/**"
        };
    }

}
