package com.recruitpro.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String title;

    // ========== Quan hệ nhiều job thuộc về một company ==========
    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    // =============================================================
}