package com.john.study.jops_app.features.jops.dto;

import com.john.study.jops_app.features.companies.entity.CompanyStatus;
import com.john.study.jops_app.features.companies.entity.CompanyVerificationStatus;
import com.john.study.jops_app.features.jops.entity.ContractModel;
import com.john.study.jops_app.features.jops.entity.Job;
import com.john.study.jops_app.features.jops.entity.WorkingModel;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

/**
 * DTO for {@link Job}
 */
public record JobResponseDto(Instant createdAt, String createdBy, Instant updatedAt, String updatedBy, UUID id,
                             String title, WorkingModel workingModel, String jopDescription, ContractModel contractModel,
                             Integer numberOfApplications, Boolean isOpen, Double salary, UUID companyId,
                             String companyName, String companySlug, String companyLegalName, String companyDescription,
                             Long companyIndustryId, String companyCompanySize, String companyCompanyType,
                             Integer companyFoundedYear, String companyWebsiteUrl, String companyLogoUrl,
                             String companyCoverImageUrl, String companyHeadquartersCountry,
                             String companyHeadquartersCity, String companyHeadquartersAddress, String companyPhone,
                             String companyEmail, String companyLinkedinUrl, String companyFacebookUrl,
                             String companyTwitterUrl, String companyInstagramUrl, Boolean companyIsVerified,
                             CompanyVerificationStatus companyVerificationStatus, CompanyStatus companyStatus,
                             Long companyCreatedByUserId, Instant companyDeletedAt) implements Serializable {
}