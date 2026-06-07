package com.john.study.jops_app.features.contact.entity;

import com.john.study.jops_app.config.audit.AuditorAwareImpl;
import com.john.study.jops_app.config.base.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "CONTACT")
public class Contact extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ID")
    UUID id;
    @Column(name = "USER_NAME", nullable = false)
    String userName;
    @Column(name = "EMAIL", nullable = false)
    String email;
    @Column(name = "REASON", nullable = false)
    String reason;
    @Column(name = "MESSAGE", nullable = false)
    String message;
    @Enumerated(value = EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    ContactStatus status = ContactStatus.PENDING;
    @Enumerated(value = EnumType.STRING)
    @Column(name = "USER_TYPE", nullable = false)
    ContactUserType userType = ContactUserType.OTHER;

}
