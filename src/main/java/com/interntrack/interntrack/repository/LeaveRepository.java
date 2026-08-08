package com.interntrack.interntrack.repository;

import com.interntrack.interntrack.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRepository extends JpaRepository<Leave, Long> {
}