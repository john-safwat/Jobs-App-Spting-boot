package com.john.study.jops_app.features.auth.conroller;

import com.john.study.jops_app.config.base.BaseResponse;
import com.john.study.jops_app.features.auth.dto.LoginRequestDto;
import com.john.study.jops_app.features.auth.dto.LoginResponseDto;
import com.john.study.jops_app.features.auth.dto.RegisterRequestDto;
import com.john.study.jops_app.features.auth.service.IUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/auth")
@EnableMethodSecurity
@RequiredArgsConstructor
public class AuthController {

    private final IUserService userService;

    @PreAuthorize("permitAll()")
    @PostMapping("/login")
    public ResponseEntity<BaseResponse<LoginResponseDto>> login(@RequestBody @Valid LoginRequestDto loginRequestDto) {
        var response = userService.login(loginRequestDto);
        return ResponseEntity.status(response.code()).body(response);
    }

    @PreAuthorize("permitAll()")
    @PostMapping("/register")
    public ResponseEntity<BaseResponse<LoginResponseDto>> register(@RequestBody @Valid RegisterRequestDto registerRequestDto) {
        var response = userService.registerUser(registerRequestDto);
        return ResponseEntity.status(response.code()).body(response);
    }

}
