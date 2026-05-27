package com.recruitpro.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobCreateDTO {

    @NotBlank(message = "Tiêu đề tin tuyển dụng không được để trống")
    private String title;

    // ========== QUAN TRỌNG: Phải có @Valid và @NotNull ==========
    @NotNull(message = "Thông tin công ty không được để trống")
    @Valid
    private CompanyDTO company;
    // =============================================================
}