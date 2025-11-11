package com.example.apexSelect.dto;

import com.example.apexSelect.model.EmploymentType;
import lombok.Data;

@Data
public class VacancyDto {
    private Long id;
    private String title;
    private String description;
    private String requirements;
    private String location;
    private Double salary;
    private EmploymentType employmentType;
}