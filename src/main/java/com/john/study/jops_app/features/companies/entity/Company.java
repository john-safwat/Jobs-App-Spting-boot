package com.john.study.jops_app.features.companies.entity;

import com.john.study.jops_app.config.base.BaseEntity;
import com.john.study.jops_app.features.jops.entity.Job;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "COMPANIES")
@Data
public class Company extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ID", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "SLUG", nullable = false, unique = true)
    private String slug;

    @Column(name = "LEGAL_NAME")
    private String legalName;

    @Column(name = "DESCRIPTION", nullable = false)
    private String description;

    @Column(name = "INDUSTRY_ID")
    private Long industryId;

    @Column(name = "COMPANY_SIZE")
    private String companySize;

    @Column(name = "COMPANY_TYPE")
    private String companyType;

    @Column(name = "FOUNDED_YEAR")
    private Integer foundedYear;

    @Column(name = "WEBSITE_URL")
    private String websiteUrl;

    @Column(name = "LOGO_URL")
    private String logoUrl;

    @Column(name = "COVER_IMAGE_URL")
    private String coverImageUrl;

    @Column(name = "HEADQUARTERS_COUNTRY")
    private String headquartersCountry;

    @Column(name = "HEADQUARTERS_CITY")
    private String headquartersCity;

    @Column(name = "HEADQUARTERS_ADDRESS")
    private String headquartersAddress;

    @Column(name = "PHONE")
    private String phone;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "LINKEDIN_URL")
    private String linkedinUrl;

    @Column(name = "FACEBOOK_URL")
    private String facebookUrl;

    @Column(name = "TWITTER_URL")
    private String twitterUrl;

    @Column(name = "INSTAGRAM_URL")
    private String instagramUrl;

    @Column(name = "IS_VERIFIED", nullable = false)
    private Boolean isVerified = false;


    @Enumerated(EnumType.STRING)
    @Column(name = "VERIFICATION_STATUS", nullable = false)
    private CompanyVerificationStatus verificationStatus = CompanyVerificationStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private CompanyStatus status = CompanyStatus.ACTIVE;

    @Column(name = "CREATED_BY_USER_ID")
    private Long createdByUserId;

    @Column(name = "DELETED_AT")
    private Instant deletedAt;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Job> jobs = new ArrayList<>();

}