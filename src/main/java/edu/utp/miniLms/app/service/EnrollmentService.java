package edu.utp.miniLms.app.service;

import edu.utp.miniLms.app.dto.EnrollmentResponse;
import edu.utp.miniLms.app.model.jpa.CourseEntity;
import edu.utp.miniLms.app.model.jpa.EnrollmentEntity;
import edu.utp.miniLms.app.model.jpa.UserEntity;
import edu.utp.miniLms.app.repository.CourseRepository;
import edu.utp.miniLms.app.repository.EnrollmentRepository;
import edu.utp.miniLms.app.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public List<EnrollmentResponse> getMyCourses(String username) {
        return enrollmentRepository.findByUserUsername(username)
                .stream()
                .map(EnrollmentEntity::getCourse)
                .map(this::toDto)
                .toList();
    }

    private EnrollmentResponse toDto(CourseEntity course) {
        return EnrollmentResponse.builder()
                .courseId(course.getId())
                .title(course.getTitle())
                .instructor(course.getInstructor())
                .build();
    }

    @Transactional
    public void enroll(String username, Long courseId) {

        if (enrollmentRepository.existsByUserUsernameAndCourseId(username, courseId)) {
            throw new IllegalStateException("Ya estás inscrito en este curso");
        }

        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        EnrollmentEntity enrollment = EnrollmentEntity.builder()
                .user(user)
                .course(course)
                .build();

        enrollmentRepository.save(enrollment);
    }

    @Transactional
    public void unenroll(String username, Long courseId) {
        enrollmentRepository.deleteByUserUsernameAndCourseId(username, courseId);
    }
}
