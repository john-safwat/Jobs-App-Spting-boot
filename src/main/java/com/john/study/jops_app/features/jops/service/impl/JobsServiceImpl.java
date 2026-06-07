package com.john.study.jops_app.features.jops.service.impl;

import com.john.study.jops_app.features.companies.repository.CompaniesRepository;
import com.john.study.jops_app.features.jops.dto.JobDto;
import com.john.study.jops_app.features.jops.dto.JobResponseDto;
import com.john.study.jops_app.features.jops.entity.Job;
import com.john.study.jops_app.features.jops.mapper.JobsMapper;
import com.john.study.jops_app.features.jops.repository.JobsRepository;
import com.john.study.jops_app.features.jops.service.IJobsServices;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class JobsServiceImpl implements IJobsServices {
    private final JobsRepository jobsRepository;
    private final CompaniesRepository companiesRepository;
    private final JobsMapper jobsMapper;

    @Override
    public JobResponseDto createJop(JobDto jobDto) {
        Job job = new Job();
        BeanUtils.copyProperties(jobDto, job);
        var company = companiesRepository.findCompanyByUUID(UUID.fromString(jobDto.companyId()));
        job.setCompany(company);
        job.setIsOpen(true);
        job.setNumberOfApplications(0);
        job = jobsRepository.save(job);
        return jobsMapper.mapJopToJopResponseDto(job);
    }
}
