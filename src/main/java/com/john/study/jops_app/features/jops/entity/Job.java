package com.john.study.jops_app.features.jops.entity;

import com.john.study.jops_app.config.base.BaseEntity;
import com.john.study.jops_app.features.companies.entity.Company;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "job")
public class Job extends BaseEntity {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @Column(name = "TITLE")
    String title;


    @Enumerated(value = EnumType.STRING)
    @Column(name = "WORKING_MODEL")
    WorkingModel workingModel;

    @Column(name = "JOP_DESCRIPTION", columnDefinition = "TEXT")
    String jopDescription;


    @Enumerated(value = EnumType.STRING)
    @Column(name = "CONTRACT_MODEL")
    ContractModel contractModel;

    @Column(name = "NUMBER_OF_APPLICATION")
    Integer numberOfApplications;

    @Column(name = "IS_OPEN")
    Boolean isOpen;

    @Column(name = "SALARY")
    Double salary;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "COMPANY_ID", nullable = false)
    Company company;
}