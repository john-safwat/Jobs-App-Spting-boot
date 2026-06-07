package com.john.study.jops_app.config.base;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Setter
@Getter
@EntityListeners(AuditingEntityListener.class)
@MappedSuperclass
public class BaseEntity {


    @CreatedDate
    @CreationTimestamp
    @Column(name = "CREATED_AT", nullable = false , updatable = false)
    Instant createdAt;
    @CreatedBy
    @Column(name = "CREATED_BY", nullable = false , updatable = false)
    String createdBy;

    @UpdateTimestamp
    @LastModifiedDate
    @Column(name = "UPDATED_AT")
    Instant updatedAt;

    @LastModifiedBy
    @Column(name = "UPDATED_By")
    String updatedBy;

}
