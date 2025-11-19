package com.qa.qa_engineers_backend.repository;

import com.qa.qa_engineers_backend.entity.Tester;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TesterRepository extends JpaRepository<Tester, Long> {
}
