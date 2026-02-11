package edu.utp.minilms.app.service;

import edu.utp.minilms.app.model.jpa.CourseEntity;
import edu.utp.minilms.app.model.jpa.EnrollmentEntity;
import edu.utp.minilms.app.model.jpa.UserEntity;
import edu.utp.minilms.app.repository.CourseRepository;
import edu.utp.minilms.app.repository.EnrollmentRepository;
import edu.utp.minilms.app.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             CourseRepository courseRepository,
                             UserRepository userRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    public List<CourseEntity> getMyEnrollments(String username) {
        return enrollmentRepository.findByUserUsername(username)
                .stream()
                .map(EnrollmentEntity::getCourse)
                .toList();
    }

    public void enroll(String username, Long courseId) {

        if (enrollmentRepository.existsByUserUsernameAndCourseId(username, courseId)) {
            throw new IllegalStateException("Ya estás inscrito en este curso");
        }

        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        EnrollmentEntity enrollment = new EnrollmentEntity(user, course);
        enrollmentRepository.save(enrollment);
    }

    public void unenroll(String username, Long courseId) {

        EnrollmentEntity enrollment = enrollmentRepository
                .findByUserUsernameAndCourseId(username, courseId)
                .orElseThrow(() -> new RuntimeException("No estás inscrito en este curso"));

        enrollmentRepository.delete(enrollment);
    }
}

