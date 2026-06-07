package com.john.study.jops_app.features.contact.service.impl;

import com.john.study.jops_app.features.contact.dto.ContactRequestDto;
import com.john.study.jops_app.features.contact.dto.ContactResponseDto;
import com.john.study.jops_app.features.contact.mapper.ContactMapper;
import com.john.study.jops_app.features.contact.repository.ContactRepository;
import com.john.study.jops_app.features.contact.service.IContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements IContactService {

    private final ContactRepository contactRepository;
    private final ContactMapper contactMapper;

    @Override
    public ContactResponseDto createContactRequest(ContactRequestDto contactRequestDto) {
        var contact = contactMapper.mapContactRequestToContact(contactRequestDto);
        contactRepository.save(contact);
        return contactMapper.mapContactToContactResponseDto(contact);
    }
}
