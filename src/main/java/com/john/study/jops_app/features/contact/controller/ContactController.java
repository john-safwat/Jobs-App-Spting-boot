package com.john.study.jops_app.features.contact.controller;

import com.john.study.jops_app.config.base.BaseResponse;
import com.john.study.jops_app.features.contact.dto.ContactRequestDto;
import com.john.study.jops_app.features.contact.dto.ContactResponseDto;
import com.john.study.jops_app.features.contact.service.IContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/contact")
@RequiredArgsConstructor
public class ContactController {

    private final IContactService contactService;

    @PostMapping("")
    ResponseEntity<BaseResponse<ContactResponseDto>> createContactRequest(@RequestBody @Valid ContactRequestDto contactRequestDto) {
        var response = contactService.createContactRequest(contactRequestDto);
        return ResponseEntity.ok(BaseResponse.success("Your request Has Created Successfully", HttpStatus.OK.value(), response));
    }

}
