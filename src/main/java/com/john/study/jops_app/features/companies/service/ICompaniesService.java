package com.john.study.jops_app.features.companies.service;

import com.john.study.jops_app.features.companies.dto.CompanyCreationRequestDto;
import com.john.study.jops_app.features.companies.dto.CompanyResponseDto;
import com.john.study.jops_app.features.companies.entity.Company;

import java.util.List;
import java.util.UUID;

public interface ICompaniesService {

    CompanyResponseDto createNewCompany(CompanyCreationRequestDto company);
    List<CompanyResponseDto> getAllCompanies();
    CompanyResponseDto getCompanyByUUID(UUID id);
}
