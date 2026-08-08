package com.interntrack.interntrack.repository;

import com.interntrack.interntrack.entity.Intern;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternRepository extends JpaRepository<Intern, Long> {

}