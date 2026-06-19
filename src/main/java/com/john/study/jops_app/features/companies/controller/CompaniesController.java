package com.john.study.jops_app.features.companies.controller;

import com.john.study.jops_app.config.base.BaseResponse;
import com.john.study.jops_app.features.companies.dto.CompanyCreationRequestDto;
import com.john.study.jops_app.features.companies.dto.CompanyResponseDto;
import com.john.study.jops_app.features.companies.entity.Company;
import com.john.study.jops_app.features.companies.service.ICompaniesService;
import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.ast.Var;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

import static org.springframework.security.authorization.AuthorityReactiveAuthorizationManager.hasRole;

@RestController
@RequestMapping("v1/companies")
@RequiredArgsConstructor
@EnableMethodSecurity
public class CompaniesController {

    private final ICompaniesService companiesService;

    @GetMapping(path = {"", "/"})
    @PostAuthorize("hasAnyRole('SYS_USER')")
    public ResponseEntity<BaseResponse<Map<String, Object>>> getCompanies() {

        var companies = companiesService.getAllCompanies();
        var response = BaseResponse.success("fetched successfully", HttpStatus.OK.value(), Map.of("data", companies, "length", companies.size()));
        return ResponseEntity.ok(response);
    }

    @PostMapping(path = {"", "/", "/create"})
    public ResponseEntity<BaseResponse<CompanyResponseDto>> createCompany(@RequestBody CompanyCreationRequestDto company) {
        var response = companiesService.createNewCompany(company);
        return ResponseEntity.ok(BaseResponse.success("Company Create successfully", HttpStatus.OK.value(), response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<CompanyResponseDto>> getCompanyByUUID(@PathVariable UUID id) {
        return ResponseEntity.ok(BaseResponse.success("Company fetched successfully", HttpStatus.OK.value(), companiesService.getCompanyByUUID(id)));
    }
}
