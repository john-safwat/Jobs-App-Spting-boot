package com.john.study.jops_app.features.jops.service;

import com.john.study.jops_app.features.jops.dto.JobDto;
import com.john.study.jops_app.features.jops.dto.JobResponseDto;

public interface IJobsServices {
    JobResponseDto createJop(JobDto jopDto);

}
