package com.john.study.jops_app.features.auth.service;

import com.john.study.jops_app.config.base.BaseResponse;
import com.john.study.jops_app.features.auth.dto.LoginRequestDto;
import com.john.study.jops_app.features.auth.dto.LoginResponseDto;
import com.john.study.jops_app.features.auth.dto.RegisterRequestDto;
import com.john.study.jops_app.features.auth.dto.UserDto;

public interface IUserService {
    BaseResponse<LoginResponseDto> registerUser(RegisterRequestDto requestDto);
    BaseResponse<LoginResponseDto> login(LoginRequestDto loginRequestDto);
}
