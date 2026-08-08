package com.interntrack.interntrack.service;

import com.interntrack.interntrack.entity.Intern;
import com.interntrack.interntrack.repository.InternRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InternService {

    private final InternRepository internRepository;

    public InternService(InternRepository internRepository) {
        this.internRepository = internRepository;
    }

    public Intern saveIntern(Intern intern) {

        if (intern.getStatus() == null || intern.getStatus().isBlank()) {
            intern.setStatus("Bekliyor");
        }

        return internRepository.save(intern);
    }

    public List<Intern> getAllInterns() {
        return internRepository.findAll();
    }

    public void deleteIntern(Long id) {
        internRepository.deleteById(id);
    }

    public Intern updateIntern(Long id, Intern intern) {
        intern.setId(id);
        return internRepository.save(intern);
    }

    public Intern getInternById(Long id) {
        return internRepository.findById(id).orElse(null);
    }

    public Intern updateStatus(Long id, String status) {

        Intern intern = internRepository.findById(id).orElse(null);

        if (intern != null) {
            intern.setStatus(status);
            return internRepository.save(intern);
        }

        return null;
    }
}