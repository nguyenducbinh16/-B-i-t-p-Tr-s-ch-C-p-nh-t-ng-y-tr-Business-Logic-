package com.recruitpro.service.impl;

import com.recruitpro.dto.JobCreateDTO;
import com.recruitpro.entity.Company;
import com.recruitpro.entity.Job;
import com.recruitpro.repository.CompanyRepository;
import com.recruitpro.repository.JobRepository;
import com.recruitpro.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Override
    @Transactional
    public Job createJob(JobCreateDTO dto) {
        // Tìm hoặc tạo mới company theo taxCode
        Company company = companyRepository.findByTaxCode(dto.getCompany().getTaxCode())
                .orElseGet(() -> {
                    Company newCompany = new Company();
                    newCompany.setName(dto.getCompany().getName());
                    newCompany.setTaxCode(dto.getCompany().getTaxCode());
                    return companyRepository.save(newCompany);
                });

        // Tạo job mới
        Job job = new Job();
        job.setTitle(dto.getTitle());
        job.setCompany(company);

        return jobRepository.save(job);
    }
}