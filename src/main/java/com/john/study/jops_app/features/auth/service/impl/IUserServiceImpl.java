package com.john.study.jops_app.features.auth.service.impl;

import com.john.study.jops_app.config.base.BaseResponse;
import com.john.study.jops_app.config.exceptions.dto.ErrorResponseDto;
import com.john.study.jops_app.config.security.JwtService;
import com.john.study.jops_app.features.auth.dto.LoginRequestDto;
import com.john.study.jops_app.features.auth.dto.LoginResponseDto;
import com.john.study.jops_app.features.auth.dto.RegisterRequestDto;
import com.john.study.jops_app.features.auth.dto.UserDto;
import com.john.study.jops_app.features.auth.entity.User;
import com.john.study.jops_app.features.auth.entity.UserRole;
import com.john.study.jops_app.features.auth.mapper.UserMapper;
import com.john.study.jops_app.features.auth.repository.UsersRepository;
import com.john.study.jops_app.features.auth.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IUserServiceImpl implements IUserService {

    private final AuthenticationManager authenticationManager;
    private final UsersRepository usersRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final CompromisedPasswordChecker compromisedPasswordChecker;

    @Override
    public BaseResponse<LoginResponseDto> registerUser(RegisterRequestDto requestDto) {
        try {
            var existed = usersRepository.existsByEmail(requestDto.email());
            if (existed) {
                return BaseResponse.fail("User already exists", HttpStatus.CONFLICT.value(), null);
            }
            var user = userMapper.mapUserDtoToUser(requestDto);

            var compromised =compromisedPasswordChecker.check(user.getPassword());
            if(compromised.isCompromised()){
                return BaseResponse.fail("Password is compromised and not allowed", HttpStatus.BAD_REQUEST.value(), null);
            }

            user.setPassword(passwordEncoder.encode(requestDto.password()));
            user.getRoles().add(UserRole.USER);
            user = usersRepository.save(user);
            var token = jwtService.generateToken(user);
            var refreshToken = jwtService.generateRefreshToken(user.getId().toString());
            return BaseResponse.success(
                    "User Created Successfully", HttpStatus.CREATED.value(),
                    new LoginResponseDto(
                            userMapper.mapUserToUserDto(user),
                            token,
                            refreshToken
                    )
            );
        } catch (Exception e) {
            return BaseResponse.fail(e.toString(), HttpStatus.BAD_REQUEST.value(), null);
        }
    }

    @Override
    public BaseResponse<LoginResponseDto> login(LoginRequestDto loginRequestDto) {
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.email(), loginRequestDto.password()));
            var user = usersRepository.findUserByEmail(loginRequestDto.email()).orElseThrow(
                    () -> new BadCredentialsException("User not found")
            );
            var token = jwtService.generateToken(user);
            var refreshToken = jwtService.generateRefreshToken(user.getId().toString());
            return BaseResponse.success(
                    "User Logged in Successfully", HttpStatus.OK.value(),
                    new LoginResponseDto(
                            userMapper.mapUserToUserDto(user),
                            token,
                            refreshToken
                    )
            );
        }catch (Exception e){
            return BaseResponse.fail(
                    e.getMessage(), HttpStatus.UNAUTHORIZED.value(), null
            );
        }
    }
}
