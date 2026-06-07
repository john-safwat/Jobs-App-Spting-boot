package com.john.study.jops_app.features.companies.service.impl;

import com.john.study.jops_app.features.companies.dto.CompanyCreationRequestDto;
import com.john.study.jops_app.features.companies.dto.CompanyResponseDto;
import com.john.study.jops_app.features.companies.entity.Company;
import com.john.study.jops_app.features.companies.mapper.CompaniesMapper;
import com.john.study.jops_app.features.companies.repository.CompaniesRepository;
import com.john.study.jops_app.features.companies.service.ICompaniesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompaniesServiceImpl implements ICompaniesService {
    private final CompaniesRepository companiesRepository;
    private final CompaniesMapper companiesMapper;

    @Override
    public CompanyResponseDto createNewCompany(CompanyCreationRequestDto company) {
        var newCompany = companiesRepository.save(companiesMapper.mapCompanyRequestDtoToCompany(company));
        return companiesMapper.mapCompanyToCompanyResponseDto(newCompany);
    }

    @Override
    public List<CompanyResponseDto> getAllCompanies() {
        return companiesRepository.findAll().stream().map(companiesMapper::mapCompanyToCompanyResponseDto).toList();
    }

    @Override
    public CompanyResponseDto getCompanyByUUID(UUID id) {
        return companiesMapper.mapCompanyToCompanyResponseDto(companiesRepository.findCompanyByUUID(id));
    }
}
