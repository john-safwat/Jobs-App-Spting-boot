package com.john.study.jops_app.features.jops.controller;

import com.john.study.jops_app.config.base.BaseResponse;
import com.john.study.jops_app.features.jops.dto.JobDto;
import com.john.study.jops_app.features.jops.dto.JobResponseDto;
import com.john.study.jops_app.features.jops.service.IJobsServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/jobs")
public class JobsController {

    private final IJobsServices jobsServices;

    @PostMapping(path = "")
    ResponseEntity<BaseResponse<JobResponseDto>> createJob(@RequestBody @Valid JobDto jobDto) {
        var jobResponse = jobsServices.createJop(jobDto);
        return ResponseEntity.ok(
                BaseResponse.success(
                        "Job Create Successfully",
                        HttpStatus.OK.value(),
                        jobResponse
                )
        );
    }

}
