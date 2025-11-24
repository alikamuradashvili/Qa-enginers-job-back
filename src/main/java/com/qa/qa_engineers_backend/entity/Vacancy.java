package com.qa.qa_engineers_backend.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "vacancies")
public class Vacancy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    private String title;
    private String level;
    private Integer salary;

    @Column(columnDefinition = "text")
    private String description;

    @Column(name = "source_url", length = 500, unique = true)
    private String sourceUrl;

    // Optional metadata parsed from listing page
    private String location;

    @Column(name = "deadline")
    private String deadline;

    @Column(name = "has_salary")
    private Boolean hasSalary;

    @CreationTimestamp
    @Column(name = "created_at")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime createdAt;
}
