package com.john.study.jops_app.features.jops.mapper;

import com.john.study.jops_app.features.jops.dto.JobResponseDto;
import com.john.study.jops_app.features.jops.entity.Job;
import org.springframework.stereotype.Component;

@Component
public class JobsMapper {

    public JobResponseDto mapJopToJopResponseDto(Job job) {
        if (job == null) {
            return null;
        }

        var company = job.getCompany();

        return new JobResponseDto(
                job.getCreatedAt(),
                job.getCreatedBy(),
                job.getUpdatedAt(),
                job.getUpdatedBy(),
                job.getId(),
                job.getTitle(),
                job.getWorkingModel(),
                job.getJopDescription(), // Assuming Jop entity holds the spelling 'jopDescription'
                job.getContractModel(),
                job.getNumberOfApplications(),
                job.getIsOpen(),
                job.getSalary(),

                // Company fields
                company.getId(),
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
                company.getStatus(),
                company.getCreatedByUserId(),
                company.getDeletedAt()
        );
    }

}
