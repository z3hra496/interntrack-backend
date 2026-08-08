package com.interntrack.interntrack.repository;

import com.interntrack.interntrack.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
}