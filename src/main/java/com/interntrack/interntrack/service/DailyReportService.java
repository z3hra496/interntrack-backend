package com.interntrack.interntrack.service;

import com.interntrack.interntrack.entity.DailyReport;
import com.interntrack.interntrack.repository.DailyReportRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DailyReportService {

    private final DailyReportRepository dailyReportRepository;

    public DailyReportService(DailyReportRepository dailyReportRepository) {
        this.dailyReportRepository = dailyReportRepository;
    }

    public DailyReport saveDailyReport(DailyReport dailyReport) {
        return dailyReportRepository.save(dailyReport);
    }

    public List<DailyReport> getAllDailyReports() {
        return dailyReportRepository.findAll();
    }

    public DailyReport updateDailyReport(Long id, DailyReport dailyReport) {
        dailyReport.setId(id);
        return dailyReportRepository.save(dailyReport);
    }

    public void deleteDailyReport(Long id) {
        dailyReportRepository.deleteById(id);
    }
}