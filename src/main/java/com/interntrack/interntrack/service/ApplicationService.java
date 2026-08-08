package com.interntrack.interntrack.service;

import com.interntrack.interntrack.entity.Application;
import com.interntrack.interntrack.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    // Başvuru Kaydet
    public Application saveApplication(Application application) {

        application.setStatus("Beklemede");

        return applicationRepository.save(application);
    }

    // Tüm Başvurular
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    // Öğrencinin Başvuruları
    public List<Application> getStudentApplications(Long studentId) {
        return applicationRepository.findByStudentId(studentId);
    }

    // Bir İlana Gelen Başvurular
    public List<Application> getInternshipApplications(Long internshipId) {
        return applicationRepository.findByInternshipId(internshipId);
    }

    // Başvuruyu Kabul Et
    public Application approveApplication(Long id){

        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Başvuru bulunamadı."));

        application.setStatus("Kabul");

        return applicationRepository.save(application);

    }

    // Başvuruyu Reddet
    public Application rejectApplication(Long id){

        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Başvuru bulunamadı."));

        application.setStatus("Red");

        return applicationRepository.save(application);

    }

}
