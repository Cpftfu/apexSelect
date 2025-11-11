package com.example.apexSelect.config;

import com.example.apexSelect.model.*;
import com.example.apexSelect.repository.UserRepository;
import com.example.apexSelect.repository.VacancyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Order(2)
public class VacancyDataInitializer implements CommandLineRunner {

    private final VacancyRepository vacancyRepository;
    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (vacancyRepository.count() == 0) {
            User recruiter = userRepository.findByEmail("recruiter@apexselect.com")
                    .orElseThrow(() -> new RuntimeException("Recruiter not found"));

            List<Vacancy> vacancies = List.of(
                createVacancy("Java Developer", 
                    "Ищем опытного Java разработчика для работы над высоконагруженным проектом в банковской сфере. Требуется участие в разработке микросервисной архитектуры.",
                    "• Опыт работы с Java 8+ и Spring Framework (Boot, MVC, Security)\n• Знание SQL и Hibernate/JPA\n• Опыт работы с микросервисной архитектурой\n• Знание Docker и Kubernetes\n• Умение писать unit-тесты",
                    "Москва", 180000.0, EmploymentType.FULL_TIME, recruiter),
                
                createVacancy("Frontend Developer (React)", 
                    "Требуется фронтенд разработчик для создания современных веб-интерфейсов. Работа над CRM системой для управления клиентами.",
                    "• Опыт работы с React.js и TypeScript\n• Знание HTML5, CSS3, Sass/Less\n• Опыт работы с Redux/MobX\n• Знание современных инструментов сборки (Webpack, Vite)\n• Понимание принципов UI/UX",
                    "Санкт-Петербург", 150000.0, EmploymentType.REMOTE, recruiter),
                
                createVacancy("DevOps Engineer", 
                    "Нужен DevOps инженер для настройки и поддержки CI/CD процессов, мониторинга и автоматизации развертывания.",
                    "• Опыт работы с Docker и Kubernetes\n• Знание облачных платформ (AWS, Azure, GCP)\n• Настройка CI/CD (Jenkins, GitLab CI, GitHub Actions)\n• Мониторинг (Prometheus, Grafana, ELK)\n• Знание Linux и скриптовых языков",
                    "Новосибирск", 160000.0, EmploymentType.FULL_TIME, recruiter),
                
                createVacancy("Data Scientist", 
                    "Ищем Data Scientist для анализа больших данных и построения ML моделей в e-commerce проекте.",
                    "• Опыт работы с Python (Pandas, NumPy, Scikit-learn)\n• Знание SQL и работы с базами данных\n• Опыт построения ML моделей\n• Знание статистики и математики\n• Опыт работы с Big Data технологиями",
                    "Екатеринбург", 200000.0, EmploymentType.PART_TIME, recruiter),
                
                createVacancy("UX/UI Designer", 
                    "Требуется дизайнер для создания интерфейсов мобильных приложений и веб-платформ.",
                    "• Опыт работы в Figma, Adobe Creative Suite\n• Понимание принципов UX research\n• Создание wireframes, mockups, prototypes\n• Знание Material Design и Apple HIG\n• Опыт работы в команде с разработчиками",
                    "Казань", 120000.0, EmploymentType.FULL_TIME, recruiter)
            );

            vacancyRepository.saveAll(vacancies);
            System.out.println("Создано " + vacancies.size() + " тестовых вакансий!");
        }
    }

    private Vacancy createVacancy(String title, String description, String requirements,
                                 String location, Double salary, EmploymentType employmentType, User recruiter) {
        Vacancy vacancy = new Vacancy();
        vacancy.setTitle(title);
        vacancy.setDescription(description);
        vacancy.setRequirements(requirements);
        vacancy.setLocation(location);
        vacancy.setSalary(salary);
        vacancy.setEmploymentType(employmentType);
        vacancy.setRecruiter(recruiter);
        vacancy.setStatus(VacancyStatus.OPEN);
        return vacancy;
    }
}