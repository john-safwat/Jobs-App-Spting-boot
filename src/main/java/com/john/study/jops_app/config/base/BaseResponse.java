package com.john.study.jops_app.config.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.john.study.jops_app.config.exceptions.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BaseResponse<T>(String message, int code, T data, ErrorResponseDto error) {


    public static <T> BaseResponse<T> success(String message, int code, T data) {
        return new BaseResponse<>(message, code, data, null);
    }

    public static <T> BaseResponse<T> fail(String message, int code, ErrorResponseDto error) {
        return new BaseResponse<>(message, code, null, error);
    }

}




