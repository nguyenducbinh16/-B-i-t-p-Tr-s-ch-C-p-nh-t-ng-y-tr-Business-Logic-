package com.recruitpro.service;

import com.recruitpro.dto.JobCreateDTO;
import com.recruitpro.entity.Job;

public interface JobService {
    Job createJob(JobCreateDTO dto);
}