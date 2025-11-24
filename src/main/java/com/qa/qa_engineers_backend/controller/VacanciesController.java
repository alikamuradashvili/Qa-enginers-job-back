package com.qa.qa_engineers_backend.controller;

import com.qa.qa_engineers_backend.entity.Vacancy;
import com.qa.qa_engineers_backend.service.JobsGeScraperService;
import com.qa.qa_engineers_backend.service.VacancyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/vacancies")
public class VacanciesController {

    private static final Logger log = LoggerFactory.getLogger(VacanciesController.class);

    private final VacancyService vacancyService;
    private final JobsGeScraperService jobsGeScraperService;

    public VacanciesController(VacancyService vacancyService, JobsGeScraperService jobsGeScraperService) {
        this.vacancyService = vacancyService;
        this.jobsGeScraperService = jobsGeScraperService;
    }

    @GetMapping
    public List<Vacancy> getAllVacancies(
            @RequestParam(name = "importPages", required = false) String importPages,
            @RequestParam(name = "cid", required = false) Integer cid,
            @RequestParam(name = "lid", required = false) Integer lid
    ) {
        try {
            int start = 1, end = 1;
            if (importPages != null && !importPages.isBlank()) {
                String s = importPages.trim();
                if (s.contains("-")) {
                    String[] parts = s.split("-", 2);
                    start = Integer.parseInt(parts[0].trim());
                    end = Integer.parseInt(parts[1].trim());
                } else {
                    start = end = Integer.parseInt(s);
                }
            }
            // Import asynchronously to keep response fast
            if (cid == null && lid == null) {
                jobsGeScraperService.importFromJobsGeAsync(start, end);
            } else {
                jobsGeScraperService.importFromJobsGeAsync(cid, lid, start, end);
            }
        } catch (Exception e) { // catch any runtime/classpath issues too
            log.warn("jobs.ge import skipped due to error: {}", e.toString());
        }
        return vacancyService.getAll();
    }

    @PostMapping
    public Vacancy addVacancy(@RequestBody Vacancy vacancy) {
        vacancy.setId(null);
        return vacancyService.add(vacancy);
    }
}
