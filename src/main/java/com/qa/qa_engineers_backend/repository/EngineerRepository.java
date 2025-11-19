package com.qa.qa_engineers_backend.repository;

import com.qa.qa_engineers_backend.entity.Engineer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EngineerRepository extends JpaRepository<Engineer, Long> {
}
