package com.john.study.jops_app.features.contact.service;

import com.john.study.jops_app.features.contact.dto.ContactRequestDto;
import com.john.study.jops_app.features.contact.dto.ContactResponseDto;
import org.springframework.stereotype.Service;

public interface IContactService {

    ContactResponseDto createContactRequest(ContactRequestDto contact);

}
