package com.john.study.jops_app.features.companies.mapper;

import com.john.study.jops_app.features.companies.dto.CompanyCreationRequestDto;
import com.john.study.jops_app.features.companies.dto.CompanyResponseDto;
import com.john.study.jops_app.features.companies.entity.Company;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@Component
public class CompaniesMapper {
    public Company mapCompanyRequestDtoToCompany(CompanyCreationRequestDto requestDto){
        Company company = new Company();
        BeanUtils.copyProperties(requestDto , company);
        return company;
    }

    public CompanyResponseDto mapCompanyToCompanyResponseDto(Company company){
        return new CompanyResponseDto(
                company.getId(),
                company.getCreatedAt(),
                company.getUpdatedAt(),
                company.getCreatedBy(),
                company.getUpdatedBy(), // maps to the 'updateBy' parameter in CompanyResponseDto
                company.getName(),
                company.getSlug(),
                company.getLegalName(),
                company.getDescription(),
                company.getIndustryId(),
                company.getCompanySize(),
                company.getCompanyType(),
                company.getFoundedYear(),
                company.getWebsiteUrl(),
                company.getLogoUrl(),
                company.getCoverImageUrl(),
                company.getHeadquartersCountry(),
                company.getHeadquartersCity(),
                company.getHeadquartersAddress(),
                company.getPhone(),
                company.getEmail(),
                company.getLinkedinUrl(),
                company.getFacebookUrl(),
                company.getTwitterUrl(),
                company.getInstagramUrl(),
                company.getIsVerified(),
                company.getVerificationStatus(),
                company.getStatus()
        );
    }
}
