package com.recruitpro.controller;

import com.recruitpro.dto.ApiResponse;
import com.recruitpro.dto.JobCreateDTO;
import com.recruitpro.entity.Job;
import com.recruitpro.service.JobService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    public ResponseEntity<ApiResponse<Job>> createJob(@Valid @RequestBody JobCreateDTO dto) {
        Job savedJob = jobService.createJob(dto);

        ApiResponse<Job> response = new ApiResponse<>(
                "SUCCESS",
                "Tạo tin tuyển dụng thành công",
                savedJob
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}