package com.example.apexSelect.repository;

import com.example.apexSelect.model.Vacancy;
import com.example.apexSelect.model.VacancyStatus;
import com.example.apexSelect.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VacancyRepository extends JpaRepository<Vacancy, Long> {
    List<Vacancy> findByRecruiter(User recruiter);
    List<Vacancy> findByRecruiterAndStatus(User recruiter, VacancyStatus status);
    List<Vacancy> findByStatus(VacancyStatus status);
    List<Vacancy> findByOrderByCreatedAtDesc();
    List<Vacancy> findByRecruiterOrderByCreatedAtDesc(User recruiter);
}