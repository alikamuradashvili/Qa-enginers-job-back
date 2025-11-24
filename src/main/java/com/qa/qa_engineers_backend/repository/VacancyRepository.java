package com.qa.qa_engineers_backend.repository;

import com.qa.qa_engineers_backend.entity.Vacancy;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface VacancyRepository extends JpaRepository<Vacancy, Long> {
    Optional<Vacancy> findBySourceUrl(String sourceUrl);
}
