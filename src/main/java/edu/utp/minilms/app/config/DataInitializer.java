package edu.utp.minilms.app.config;

import edu.utp.minilms.app.model.jpa.*;
import edu.utp.minilms.app.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository userRepo,
                               PasswordEncoder encoder) {
        return args -> {

            if (userRepo.count() == 0) {
                userRepo.save(new UserEntity("luis",
                        encoder.encode("1234"), "USER"));
            }
        };
    }

    @Bean
    @Transactional
    CommandLineRunner initCourses(
            CourseRepository courseRepository,
            TaskRepository taskRepository
    ) {
        return args -> {

            if (courseRepository.count() > 0) {
                System.out.println("initCourses: courses already exist, skipping seed");
                return;
            }

            // Crear cursos usando List.of(...)
            CourseEntity c1 = new CourseEntity();
            c1.setTitle("Java Básico");
            c1.setDescription("Fundamentos de Java");

            CourseEntity c2 = new CourseEntity();
            c2.setTitle("Spring Boot");
            c2.setDescription("Microservicios con Spring Boot");

            CourseEntity c3 = new CourseEntity();
            c3.setTitle("Angular 16");
            c3.setDescription("Frontend moderno con Angular");

            CourseEntity c4 = new CourseEntity();
            c4.setTitle("Docker");
            c4.setDescription("Contenedores y despliegue");

            CourseEntity c5 = new CourseEntity();
            c5.setTitle("PostgreSQL");
            c5.setDescription("Base de datos relacional");

            CourseEntity c6 = new CourseEntity();
            c6.setTitle("Arquitectura Hexagonal");
            c6.setDescription("Buenas prácticas backend");

            List<CourseEntity> courses = List.of(c1, c2, c3, c4, c5, c6);

            // Persistir cursos
            courseRepository.saveAll(courses);

            int totalCourses = courses.size();
            int totalTasks = 0;

            // Crear tareas por curso y persistir con saveAll
            for (CourseEntity course : courses) {

                TaskEntity t1 = new TaskEntity("Introducción", "Conceptos iniciales", course);
                TaskEntity t2 = new TaskEntity("Ejercicio práctico", "Resolver ejercicios", course);
                TaskEntity t3 = new TaskEntity("Proyecto pequeño", "Implementación guiada", course);
                TaskEntity t4 = new TaskEntity("Evaluación final", "Prueba del curso", course);

                List<TaskEntity> tasks = List.of(t1, t2, t3, t4);

                taskRepository.saveAll(tasks);
                totalTasks += tasks.size();

                System.out.println("Inserted course: " + course.getTitle() + " with " + tasks.size() + " tasks");
            }

            System.out.println("Seed complete - courses: " + totalCourses + ", tasks: " + totalTasks);
        };
    }
}
