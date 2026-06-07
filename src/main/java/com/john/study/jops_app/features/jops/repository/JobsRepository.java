package com.john.study.jops_app.features.jops.repository;

import com.john.study.jops_app.features.jops.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface JobsRepository extends JpaRepository<Job, UUID> {
}
