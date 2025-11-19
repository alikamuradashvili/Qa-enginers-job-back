package com.qa.qa_engineers_backend.service;

import com.qa.qa_engineers_backend.entity.Tester;
import com.qa.qa_engineers_backend.repository.TesterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TesterService {

    private final TesterRepository testerRepository;

    public TesterService(TesterRepository testerRepository) {
        this.testerRepository = testerRepository;
    }

    public List<Tester> getAll() {
        return testerRepository.findAll();
    }

    public Tester add(Tester tester) {
        return testerRepository.save(tester);
    }
}
