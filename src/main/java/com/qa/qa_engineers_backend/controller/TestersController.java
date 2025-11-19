package com.qa.qa_engineers_backend.controller;

import com.qa.qa_engineers_backend.entity.Tester;
import com.qa.qa_engineers_backend.service.TesterService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/testers")
public class TestersController {

    private final TesterService testerService;

    public TestersController(TesterService testerService) {
        this.testerService = testerService;
    }

    @GetMapping
    public List<Tester> getAllTesters() {
        return testerService.getAll();
    }

    @PostMapping
    public Tester addTester(@RequestBody Tester tester) {
        // Ensure a new record is created even if client sends id=0
        tester.setId(null);
        return testerService.add(tester);
    }
}
