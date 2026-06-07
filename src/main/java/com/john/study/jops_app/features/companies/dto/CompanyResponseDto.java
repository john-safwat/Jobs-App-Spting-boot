package com.john.study.jops_app.features.companies.dto;

import com.john.study.jops_app.features.companies.entity.CompanyStatus;
import com.john.study.jops_app.features.companies.entity.CompanyVerificationStatus;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

public record CompanyResponseDto(UUID id, Instant createdAt, Instant updatedAt, String createdBy,
                                 String updateBy, String name, String slug, String legalName,
                                 String description, Long industryId, String companySize, String companyType,
                                 Integer foundedYear, String websiteUrl, String logoUrl, String coverImageUrl,
                                 String headquartersCountry, String headquartersCity,
                                 String headquartersAddress, String phone, String email, String linkedinUrl,
                                 String facebookUrl, String twitterUrl, String instagramUrl, Boolean isVerified,
                                 CompanyVerificationStatus verificationStatus, CompanyStatus status){
}
