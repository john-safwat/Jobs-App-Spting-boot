package com.john.study.jops_app.features.contact.mapper;

import com.john.study.jops_app.features.contact.dto.ContactRequestDto;
import com.john.study.jops_app.features.contact.dto.ContactResponseDto;
import com.john.study.jops_app.features.contact.entity.Contact;
import com.john.study.jops_app.features.contact.entity.ContactStatus;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Instant;


@Component
public class ContactMapper {

    public Contact mapContactRequestToContact(ContactRequestDto contactRequestDto) {
        Contact contact = new Contact();
        BeanUtils.copyProperties(contactRequestDto, contact);
        contact.setStatus(ContactStatus.PENDING);
        return contact;
    }


    public ContactResponseDto mapContactToContactResponseDto(Contact contact) {
        return new ContactResponseDto(contact.getId(), contact.getUserName(), contact.getEmail(), contact.getReason(), contact.getMessage(), contact.getStatus(), contact.getUserType());
    }

}
