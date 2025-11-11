package com.example.apexSelect.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/candidate")
public class CandidateController {
    
    @GetMapping("/dashboard")
    public String candidateDashboard() {
        return "candidate/dashboard";
    }
}