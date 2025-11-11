package com.example.apexSelect.controller;

import com.example.apexSelect.dto.VacancyDto;
import com.example.apexSelect.model.Vacancy;
import com.example.apexSelect.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/recruiter/vacancies")
@RequiredArgsConstructor
public class VacancyController {
    
    private final VacancyService vacancyService;
    
    @GetMapping
    public String listVacancies(Model model) {
        List<Vacancy> vacancies = vacancyService.getCurrentUserVacancies();
        model.addAttribute("vacancies", vacancies);
        return "recruiter/vacancies";
    }
    
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("vacancy", new VacancyDto());
        model.addAttribute("employmentTypes", com.example.apexSelect.model.EmploymentType.values());
        return "recruiter/create-vacancy";
    }
    
    @PostMapping("/create")
    public String createVacancy(@ModelAttribute VacancyDto vacancyDto, 
                               RedirectAttributes redirectAttributes) {
        try {
            vacancyService.createVacancy(vacancyDto);
            redirectAttributes.addFlashAttribute("success", "Вакансия успешно создана!");
            return "redirect:/recruiter/vacancies";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при создании вакансии");
            return "redirect:/recruiter/vacancies/create";
        }
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, 
                              RedirectAttributes redirectAttributes) {
        Optional<Vacancy> vacancy = vacancyService.getVacancyById(id);
        
        if (vacancy.isPresent()) {
            VacancyDto vacancyDto = new VacancyDto();
            vacancyDto.setId(vacancy.get().getId());
            vacancyDto.setTitle(vacancy.get().getTitle());
            vacancyDto.setDescription(vacancy.get().getDescription());
            vacancyDto.setRequirements(vacancy.get().getRequirements());
            vacancyDto.setLocation(vacancy.get().getLocation());
            vacancyDto.setSalary(vacancy.get().getSalary());
            vacancyDto.setEmploymentType(vacancy.get().getEmploymentType());
            
            model.addAttribute("vacancy", vacancyDto);
            model.addAttribute("employmentTypes", com.example.apexSelect.model.EmploymentType.values());
            return "recruiter/edit-vacancy";
        } else {
            redirectAttributes.addFlashAttribute("error", "Вакансия не найдена");
            return "redirect:/recruiter/vacancies";
        }
    }
    
    @PostMapping("/edit/{id}")
    public String updateVacancy(@PathVariable Long id, 
                               @ModelAttribute VacancyDto vacancyDto,
                               RedirectAttributes redirectAttributes) {
        boolean success = vacancyService.updateVacancy(id, vacancyDto);
        
        if (success) {
            redirectAttributes.addFlashAttribute("success", "Вакансия успешно обновлена!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Ошибка при обновлении вакансии");
        }
        return "redirect:/recruiter/vacancies";
    }
    
    @PostMapping("/delete/{id}")
    public String deleteVacancy(@PathVariable Long id, 
                               RedirectAttributes redirectAttributes) {
        boolean success = vacancyService.deleteVacancy(id);
        
        if (success) {
            redirectAttributes.addFlashAttribute("success", "Вакансия успешно удалена!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Ошибка при удалении вакансии");
        }
        return "redirect:/recruiter/vacancies";
    }
    
    @PostMapping("/close/{id}")
    public String closeVacancy(@PathVariable Long id, 
                              RedirectAttributes redirectAttributes) {
        boolean success = vacancyService.closeVacancy(id);
        
        if (success) {
            redirectAttributes.addFlashAttribute("success", "Вакансия закрыта!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Ошибка при закрытии вакансии");
        }
        return "redirect:/recruiter/vacancies";
    }
}