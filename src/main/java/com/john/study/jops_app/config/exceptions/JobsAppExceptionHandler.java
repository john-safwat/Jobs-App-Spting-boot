package com.john.study.jops_app.config.exceptions;

import com.john.study.jops_app.config.base.BaseResponse;
import com.john.study.jops_app.config.exceptions.dto.ErrorResponseDto;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class JobsAppExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse<Object>> handleException(Exception exception, WebRequest webRequest) {

        return new ResponseEntity<>(BaseResponse.fail(exception.toString(), HttpStatus.INTERNAL_SERVER_ERROR.value(), new ErrorResponseDto(("Internal Server Error Duo to : " + webRequest.getDescription(false)), HttpStatus.INTERNAL_SERVER_ERROR, webRequest.getContextPath(), Instant.now())), HttpStatus.INTERNAL_SERVER_ERROR);

    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<BaseResponse<Object>> handleAuthenticationException(AuthenticationException exception, WebRequest webRequest) {
        return new ResponseEntity<>(BaseResponse.fail(exception.getMessage(), HttpStatus.UNAUTHORIZED.value(), new ErrorResponseDto(("Authentication failed : " + exception.getMessage()), HttpStatus.UNAUTHORIZED, webRequest.getContextPath(), Instant.now())), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<BaseResponse<Object>> handleAccessDeniedException(AccessDeniedException exception, WebRequest webRequest) {
        return new ResponseEntity<>(BaseResponse.fail(exception.getMessage(), HttpStatus.FORBIDDEN.value(), new ErrorResponseDto(("Access Denied : you don't have permission to access " + webRequest.getDescription(false)), HttpStatus.FORBIDDEN, webRequest.getContextPath(), Instant.now())), HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<BaseResponse<Object>> handleExpiredJwtException(ExpiredJwtException exception, WebRequest webRequest) {
        return new ResponseEntity<>(BaseResponse.fail("JWT token has expired", HttpStatus.UNAUTHORIZED.value(), new ErrorResponseDto("JWT token has expired, please login again", HttpStatus.UNAUTHORIZED, webRequest.getContextPath(), Instant.now())), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(JwtException.class)
    public ResponseEntity<BaseResponse<Object>> handleJwtException(JwtException exception, WebRequest webRequest) {
        return new ResponseEntity<>(BaseResponse.fail("Invalid JWT token", HttpStatus.UNAUTHORIZED.value(), new ErrorResponseDto(("Invalid JWT token : " + exception.getMessage()), HttpStatus.UNAUTHORIZED, webRequest.getContextPath(), Instant.now())), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponse<Object>> handleException(MethodArgumentNotValidException exception, WebRequest webRequest) {
        StringBuilder validationErrorMessage = new StringBuilder("Validation Error at : \n");
        for(int i =0 ; i<exception.getAllErrors().size() ; i++){
            validationErrorMessage.append("- ").append(exception.getAllErrors().get(i).getDefaultMessage()).append("\n");
        }
        return new ResponseEntity<>(BaseResponse.fail("Validation Error", HttpStatus.BAD_REQUEST.value(), new ErrorResponseDto(validationErrorMessage.toString(), HttpStatus.BAD_REQUEST, webRequest.getContextPath(), Instant.now())), HttpStatus.BAD_REQUEST);

    }

}
