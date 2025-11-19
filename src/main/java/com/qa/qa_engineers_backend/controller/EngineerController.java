package com.qa.qa_engineers_backend.controller;

import com.qa.qa_engineers_backend.entity.Engineer;
import com.qa.qa_engineers_backend.service.EngineerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/engineers")
@CrossOrigin(origins = "*")
public class EngineerController {

    private final EngineerService engineerService;

    public EngineerController(EngineerService engineerService) {
        this.engineerService = engineerService;
    }

    @GetMapping
    public List<Engineer> getAllEngineers() {
        return engineerService.getAll();
    }
}
