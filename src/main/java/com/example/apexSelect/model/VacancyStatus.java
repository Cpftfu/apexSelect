package com.example.apexSelect.model;

public enum VacancyStatus {
    OPEN("Открыта"),
    CLOSED("Закрыта"),
    DRAFT("Черновик"),
    ON_HOLD("На паузе");
    
    private final String displayName;
    
    VacancyStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}