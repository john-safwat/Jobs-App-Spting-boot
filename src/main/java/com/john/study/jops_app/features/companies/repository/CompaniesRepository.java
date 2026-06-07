package com.john.study.jops_app.features.companies.repository;

import com.john.study.jops_app.features.companies.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CompaniesRepository extends JpaRepository<Company, UUID> {

    @Query("select company from Company company where company.id = :id")
    Company findCompanyByUUID(UUID id);
}
