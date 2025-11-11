package com.example.apexSelect.config;

import com.example.apexSelect.model.Role;
import com.example.apexSelect.model.User;
import com.example.apexSelect.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Создаем тестовых пользователей, если их нет
        if (userRepository.count() == 0) {
            // Администратор
            User admin = new User();
            admin.setEmail("admin@apexselect.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setRoles(Set.of(Role.ROLE_ADMIN));
            userRepository.save(admin);

            // Рекрутер
            User recruiter = new User();
            recruiter.setEmail("recruiter@apexselect.com");
            recruiter.setPassword(passwordEncoder.encode("recruiter123"));
            recruiter.setFirstName("Recruiter");
            recruiter.setLastName("User");
            recruiter.setRoles(Set.of(Role.ROLE_RECRUITER));
            userRepository.save(recruiter);

            // Менеджер
            User manager = new User();
            manager.setEmail("manager@apexselect.com");
            manager.setPassword(passwordEncoder.encode("manager123"));
            manager.setFirstName("Manager");
            manager.setLastName("User");
            manager.setRoles(Set.of(Role.ROLE_MANAGER));
            userRepository.save(manager);

            // Кандидат
            User candidate = new User();
            candidate.setEmail("candidate@apexselect.com");
            candidate.setPassword(passwordEncoder.encode("candidate123"));
            candidate.setFirstName("Candidate");
            candidate.setLastName("User");
            candidate.setRoles(Set.of(Role.ROLE_CANDIDATE));
            userRepository.save(candidate);

            System.out.println("Тестовые пользователи созданы!");
            System.out.println("Админ: admin@apexselect.com / admin123");
            System.out.println("Рекрутер: recruiter@apexselect.com / recruiter123");
            System.out.println("Менеджер: manager@apexselect.com / manager123");
            System.out.println("Кандидат: candidate@apexselect.com / candidate123");
        }
    }
}