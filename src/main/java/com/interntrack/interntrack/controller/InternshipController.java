package com.interntrack.interntrack.controller;

import com.interntrack.interntrack.entity.Internship;
import com.interntrack.interntrack.service.InternshipService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internships")
@CrossOrigin(origins = "*")
public class InternshipController {

    private final InternshipService internshipService;

    public InternshipController(InternshipService internshipService) {
        this.internshipService = internshipService;
    }

    // İlan Ekle
    @PostMapping
    public Internship saveInternship(@RequestBody Internship internship) {
        return internshipService.saveInternship(internship);
    }

    // Tüm İlanları Getir
    @GetMapping
    public List<Internship> getAllInternships() {
        return internshipService.getAllInternships();
    }

    // İlan Sil
    @DeleteMapping("/{id}")
    public void deleteInternship(@PathVariable Long id) {
        internshipService.deleteInternship(id);
    }

    // İlan Güncelle
    @PutMapping("/{id}")
    public Internship updateInternship(@PathVariable Long id,
                                       @RequestBody Internship internship) {
        return internshipService.updateInternship(id, internship);
    }
}