package com.qa.qa_engineers_backend.controller;

import com.qa.qa_engineers_backend.entity.Vacancy;
import com.qa.qa_engineers_backend.service.VacancyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vacancies")
public class VacanciesController {

    private final VacancyService vacancyService;

    public VacanciesController(VacancyService vacancyService) {
        this.vacancyService = vacancyService;
    }

    @GetMapping
    public List<Vacancy> getAllVacancies() {
        return vacancyService.getAll();
    }

    @PostMapping
    public Vacancy addVacancy(@RequestBody Vacancy vacancy) {
        vacancy.setId(null);
        return vacancyService.add(vacancy);
    }
}

