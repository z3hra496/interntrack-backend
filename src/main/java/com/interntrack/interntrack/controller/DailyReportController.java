package com.interntrack.interntrack.controller;

import com.interntrack.interntrack.entity.DailyReport;
import com.interntrack.interntrack.service.DailyReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dailyReports")
@CrossOrigin(origins = "*")
public class DailyReportController {

    private final DailyReportService dailyReportService;

    public DailyReportController(DailyReportService dailyReportService) {
        this.dailyReportService = dailyReportService;
    }

    @PostMapping
    public DailyReport saveDailyReport(@RequestBody DailyReport dailyReport) {
        return dailyReportService.saveDailyReport(dailyReport);
    }

    @GetMapping
    public List<DailyReport> getAllDailyReports() {
        return dailyReportService.getAllDailyReports();
    }

    @PutMapping("/{id}")
    public DailyReport updateDailyReport(@PathVariable Long id,
                                         @RequestBody DailyReport dailyReport) {
        return dailyReportService.updateDailyReport(id, dailyReport);
    }

    @DeleteMapping("/{id}")
    public void deleteDailyReport(@PathVariable Long id) {
        dailyReportService.deleteDailyReport(id);
    }
}