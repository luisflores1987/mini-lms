package edu.utp.miniLms.app.config;

import edu.utp.miniLms.app.model.jpa.UserEntity;
import edu.utp.miniLms.app.model.jpa.CourseEntity;
import edu.utp.miniLms.app.model.jpa.TaskEntity;
import edu.utp.miniLms.app.repository.UserRepository;
import edu.utp.miniLms.app.repository.CourseRepository;
import edu.utp.miniLms.app.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new UserEntity("luis", encoder.encode("1234"), "USER"));
                repo.save(new UserEntity("ronny", encoder.encode("4321"), "ADMIN"));
            }
        };
    }

    @Bean
    CommandLineRunner initCourses(CourseRepository courseRepo) {
        return args -> {
            if (courseRepo.count() == 0) {

                courseRepo.save(
                        CourseEntity.builder()
                                .title("Spring Boot Fundamentals")
                                .description("Introducción a Spring Boot 3")
                                .instructor("Juan Pérez")
                                .durationHours(20)
                                .build()
                );

                courseRepo.save(
                        CourseEntity.builder()
                                .title("Angular Avanzado")
                                .description("Componentes y RxJS")
                                .instructor("María Torres")
                                .durationHours(25)
                                .build()
                );

                courseRepo.save(
                        CourseEntity.builder()
                                .title("Microservicios con Spring Cloud")
                                .description("Arquitectura distribuida")
                                .instructor("Carlos Díaz")
                                .durationHours(30)
                                .build()
                );

                courseRepo.save(
                        CourseEntity.builder()
                                .title("Docker & Kubernetes")
                                .description("Contenedores y orquestación")
                                .instructor("Luis Gómez")
                                .durationHours(18)
                                .build()
                );

                courseRepo.save(
                        CourseEntity.builder()
                                .title("PostgreSQL Profesional")
                                .description("Optimización y performance")
                                .instructor("Ana Ríos")
                                .durationHours(22)
                                .build()
                );

                courseRepo.save(
                        CourseEntity.builder()
                                .title("Clean Code en Java")
                                .description("Buenas prácticas y SOLID")
                                .instructor("Roberto Silva")
                                .durationHours(15)
                                .build()
                );
            }
        };
    }

    @Bean
    CommandLineRunner initTasks(TaskRepository taskRepo, CourseRepository courseRepo) {
        return args -> {
            if (taskRepo.count() == 0) {

                courseRepo.findAll().forEach(course -> {

                    taskRepo.save(TaskEntity.builder()
                            .title("Introducción")
                            .description("Revisar conceptos básicos")
                            .course(course)
                            .build());

                    taskRepo.save(TaskEntity.builder()
                            .title("Ejercicio práctico")
                            .description("Resolver ejercicio aplicado")
                            .course(course)
                            .build());

                    taskRepo.save(TaskEntity.builder()
                            .title("Evaluación final")
                            .description("Examen del módulo")
                            .course(course)
                            .build());
                });
            }
        };
    }
}
