package com.interntrack.interntrack.controller;

import com.interntrack.interntrack.entity.Application;
import com.interntrack.interntrack.service.ApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // Başvuru Yap
    @PostMapping
    public Application saveApplication(@RequestBody Application application) {
        return applicationService.saveApplication(application);
    }

    // Tüm Başvurular
    @GetMapping
    public List<Application> getAllApplications() {
        return applicationService.getAllApplications();
    }

    // Öğrencinin Başvuruları
    @GetMapping("/student/{studentId}")
    public List<Application> getStudentApplications(@PathVariable Long studentId) {
        return applicationService.getStudentApplications(studentId);
    }

    // İlana Gelen Başvurular
    @GetMapping("/internship/{internshipId}")
    public List<Application> getInternshipApplications(@PathVariable Long internshipId) {
        return applicationService.getInternshipApplications(internshipId);
    }

    // Başvuruyu Kabul Et
    @PutMapping("/{id}/approve")
    public Application approveApplication(@PathVariable Long id) {

        return applicationService.approveApplication(id);

    }

    // Başvuruyu Reddet
    @PutMapping("/{id}/reject")
    public Application rejectApplication(@PathVariable Long id) {

        return applicationService.rejectApplication(id);

    }

}