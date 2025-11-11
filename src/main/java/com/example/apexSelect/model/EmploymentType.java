package com.example.apexSelect.model;

public enum EmploymentType {
    FULL_TIME("Полная занятость"),
    PART_TIME("Частичная занятость"),
    CONTRACT("Контракт"),
    REMOTE("Удаленная работа"),
    INTERNSHIP("Стажировка"),
    FREELANCE("Фриланс");
    
    private final String displayName;
    
    EmploymentType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}