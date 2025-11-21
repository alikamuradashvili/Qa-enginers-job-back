package com.qa.qa_engineers_backend.repository;

import com.qa.qa_engineers_backend.entity.Vacancy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VacancyRepository extends JpaRepository<Vacancy, Long> {
}

