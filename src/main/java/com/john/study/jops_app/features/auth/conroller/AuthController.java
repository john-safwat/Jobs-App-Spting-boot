package com.john.study.jops_app.features.auth.conroller;

import com.john.study.jops_app.config.base.BaseResponse;
import com.john.study.jops_app.config.exceptions.dto.ErrorResponseDto;
import com.john.study.jops_app.features.auth.dto.LoginRequestDto;
import com.john.study.jops_app.features.auth.dto.LoginResponseDto;
import com.john.study.jops_app.features.auth.dto.UserDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("v1/auth")
@EnableMethodSecurity
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;

    @PreAuthorize("permitAll()")
    @PostMapping("/login")
    public ResponseEntity<BaseResponse<LoginResponseDto>> login(@RequestBody @Valid LoginRequestDto loginRequestDto) {
        try {
            UserDto userDto = new UserDto();
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.email(), loginRequestDto.password()));
            return ResponseEntity.ok().body(BaseResponse.success(
                    "Login Successful",
                    200,
                    new LoginResponseDto(userDto, null, null)
            ));
        } catch (Exception e) {
            return ResponseEntity.ok().body(BaseResponse.fail(
                    "Login Failed",
                    200,
                    new ErrorResponseDto(
                            e.getMessage(),
                            HttpStatus.FORBIDDEN,
                            "api/v1/auth/login",
                            Instant.now()
                    )
            ));
        }
    }

}
