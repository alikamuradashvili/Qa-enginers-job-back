package com.qa.qa_engineers_backend.service;

import com.qa.qa_engineers_backend.entity.Vacancy;
import com.qa.qa_engineers_backend.repository.VacancyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VacancyService {

    private final VacancyRepository vacancyRepository;

    public VacancyService(VacancyRepository vacancyRepository) {
        this.vacancyRepository = vacancyRepository;
    }

    public List<Vacancy> getAll() {
        return vacancyRepository.findAll();
    }

    public Vacancy add(Vacancy vacancy) {
        return vacancyRepository.save(vacancy);
    }
}

