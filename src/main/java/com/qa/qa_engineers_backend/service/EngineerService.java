package com.qa.qa_engineers_backend.service;

import com.qa.qa_engineers_backend.entity.Engineer;
import com.qa.qa_engineers_backend.repository.EngineerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EngineerService {

    private final EngineerRepository engineerRepository;

    public EngineerService(EngineerRepository engineerRepository) {
        this.engineerRepository = engineerRepository;
    }

    public List<Engineer> getAll() {
        return engineerRepository.findAll();
    }
}
