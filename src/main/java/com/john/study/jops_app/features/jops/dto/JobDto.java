package com.john.study.jops_app.features.jops.dto;

import com.john.study.jops_app.features.jops.entity.ContractModel;
import com.john.study.jops_app.features.jops.entity.Job;
import com.john.study.jops_app.features.jops.entity.WorkingModel;
import jakarta.validation.constraints.*;

import java.io.Serializable;
import java.util.UUID;

/**
 * DTO for {@link Job}
 */
public record JobDto(
        @NotBlank(message = "Title Can't be empty")
        @Size(message = "Title can't be less than 5 char and 200 char", min = 5, max = 200)
        @Pattern(regexp = "^[A-Za-z0-9]+(?:[ \\-/&][A-Za-z0-9]+)*$", message = "Invalid title")
        String title,
        @Pattern(regexp = "ON_SITE|REMOTE|HYBRID", message = "Working Model should be ON_SITE, REMOTE, HYBRID")
        String workingModel,
        @NotBlank(message = "Jop Description Can't be empty")
        @Size(message = "Jop Description can't be less than 5 char and 2000 char", min = 5, max = 2000)
        String jopDescription,

        @Pattern(regexp = "FULL_TIME|PART_TIME|CONTRACT|INTERNSHIP|TEMPORARY", message = "Contract Model should be FULL_TIME, PART_TIME, CONTRACT , INTERNSHIP , TEMPORARY")
        String contractModel,

        @Min(value = 0, message = "Salary Can't be less than 0")
        @NotNull(message = "Salary Can't be Empty")
        Double salary,

        @NotBlank(message = "Company id Can't be empty")
        @Pattern(regexp = "^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$", message = "Invalid Company Id")
        String companyId) implements Serializable {
}