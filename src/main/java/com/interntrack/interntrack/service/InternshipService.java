package com.interntrack.interntrack.service;

import com.interntrack.interntrack.entity.Internship;
import com.interntrack.interntrack.repository.InternshipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InternshipService {

    private final InternshipRepository internshipRepository;

    public InternshipService(InternshipRepository internshipRepository) {
        this.internshipRepository = internshipRepository;
    }

    // İlan Ekle
    public Internship saveInternship(Internship internship) {
        return internshipRepository.save(internship);
    }

    // Tüm İlanları Getir
    public List<Internship> getAllInternships() {
        return internshipRepository.findAll();
    }

    // İlan Sil
    public void deleteInternship(Long id) {
        internshipRepository.deleteById(id);
    }

    // İlan Güncelle
    public Internship updateInternship(Long id, Internship internship) {

        Internship existing = internshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("İlan bulunamadı."));

        existing.setTitle(internship.getTitle());
        existing.setCompanyName(internship.getCompanyName());
        existing.setDescription(internship.getDescription());
        existing.setCity(internship.getCity());

        return internshipRepository.save(existing);
    }
}