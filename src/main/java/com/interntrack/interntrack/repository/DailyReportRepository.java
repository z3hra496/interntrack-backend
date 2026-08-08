package com.interntrack.interntrack.repository;

import com.interntrack.interntrack.entity.DailyReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DailyReportRepository extends JpaRepository<DailyReport, Long> {
}