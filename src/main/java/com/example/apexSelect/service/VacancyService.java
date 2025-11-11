package com.example.apexSelect.service;

import com.example.apexSelect.dto.VacancyDto;
import com.example.apexSelect.model.*;
import com.example.apexSelect.repository.VacancyRepository;
import com.example.apexSelect.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VacancyService {
    
    private final VacancyRepository vacancyRepository;
    private final UserRepository userRepository;
    
    public List<Vacancy> getCurrentUserVacancies() {
        User recruiter = getCurrentUser();
        return vacancyRepository.findByRecruiterOrderByCreatedAtDesc(recruiter);
    }
    
    public List<Vacancy> getAllActiveVacancies() {
        return vacancyRepository.findByStatus(VacancyStatus.OPEN);
    }
    
    public void createVacancy(VacancyDto vacancyDto) {
        User recruiter = getCurrentUser();
        
        Vacancy vacancy = new Vacancy();
        vacancy.setTitle(vacancyDto.getTitle());
        vacancy.setDescription(vacancyDto.getDescription());
        vacancy.setRequirements(vacancyDto.getRequirements());
        vacancy.setLocation(vacancyDto.getLocation());
        vacancy.setSalary(vacancyDto.getSalary());
        vacancy.setEmploymentType(vacancyDto.getEmploymentType());
        vacancy.setRecruiter(recruiter);
        vacancy.setStatus(VacancyStatus.OPEN); // Явно устанавливаем статус
        
        vacancyRepository.save(vacancy);
    }
    
    public Optional<Vacancy> getVacancyById(Long id) {
        return vacancyRepository.findById(id);
    }
    
    public boolean updateVacancy(Long id, VacancyDto vacancyDto) {
        Optional<Vacancy> optionalVacancy = vacancyRepository.findById(id);
        User currentUser = getCurrentUser();
        
        if (optionalVacancy.isPresent()) {
            Vacancy vacancy = optionalVacancy.get();
            
            // Проверяем, что вакансия принадлежит текущему пользователю
            if (!vacancy.getRecruiter().getId().equals(currentUser.getId())) {
                return false;
            }
            
            vacancy.setTitle(vacancyDto.getTitle());
            vacancy.setDescription(vacancyDto.getDescription());
            vacancy.setRequirements(vacancyDto.getRequirements());
            vacancy.setLocation(vacancyDto.getLocation());
            vacancy.setSalary(vacancyDto.getSalary());
            vacancy.setEmploymentType(vacancyDto.getEmploymentType());
            
            vacancyRepository.save(vacancy);
            return true;
        }
        return false;
    }
    
    public boolean deleteVacancy(Long id) {
        Optional<Vacancy> optionalVacancy = vacancyRepository.findById(id);
        User currentUser = getCurrentUser();
        
        if (optionalVacancy.isPresent()) {
            Vacancy vacancy = optionalVacancy.get();
            
            // Проверяем, что вакансия принадлежит текущему пользователю
            if (!vacancy.getRecruiter().getId().equals(currentUser.getId())) {
                return false;
            }
            
            vacancyRepository.delete(vacancy);
            return true;
        }
        return false;
    }
    
    public boolean closeVacancy(Long id) {
        Optional<Vacancy> optionalVacancy = vacancyRepository.findById(id);
        User currentUser = getCurrentUser();
        
        if (optionalVacancy.isPresent()) {
            Vacancy vacancy = optionalVacancy.get();
            
            if (!vacancy.getRecruiter().getId().equals(currentUser.getId())) {
                return false;
            }
            
            vacancy.setStatus(VacancyStatus.CLOSED);
            vacancyRepository.save(vacancy);
            return true;
        }
        return false;
    }
    
    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found: " + email));
    }
}