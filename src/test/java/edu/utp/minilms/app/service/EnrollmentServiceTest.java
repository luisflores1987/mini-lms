package edu.utp.minilms.app.service;

import edu.utp.minilms.app.model.jpa.CourseEntity;
import edu.utp.minilms.app.model.jpa.EnrollmentEntity;
import edu.utp.minilms.app.model.jpa.UserEntity;
import edu.utp.minilms.app.repository.CourseRepository;
import edu.utp.minilms.app.repository.EnrollmentRepository;
import edu.utp.minilms.app.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private EnrollmentService enrollmentService;

    private UserEntity testUser;
    private CourseEntity testCourse;

    @BeforeEach
    void setUp() {
        testUser = new UserEntity("luis", "password123", "USER");
        testUser.setId(1L);

        testCourse = new CourseEntity();
        testCourse.setId(1L);
        testCourse.setTitle("Test Course");
    }

    @Test
    void shouldEnrollUserSuccessfully() {
        // Given
        when(enrollmentRepository.existsByUserUsernameAndCourseId("luis", 1L))
                .thenReturn(false);
        when(userRepository.findByUsername("luis"))
                .thenReturn(Optional.of(testUser));
        when(courseRepository.findById(1L))
                .thenReturn(Optional.of(testCourse));

        // When
        enrollmentService.enroll("luis", 1L);

        // Then
        verify(enrollmentRepository, times(1)).save(any(EnrollmentEntity.class));
    }

    @Test
    void shouldNotAllowDuplicateEnrollment() {
        // Given
        when(enrollmentRepository.existsByUserUsernameAndCourseId("luis", 1L))
                .thenReturn(true);

        // When & Then
        assertThrows(IllegalStateException.class,
                () -> enrollmentService.enroll("luis", 1L));

        verify(enrollmentRepository, never()).save(any(EnrollmentEntity.class));
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        // Given
        when(enrollmentRepository.existsByUserUsernameAndCourseId("luis", 1L))
                .thenReturn(false);
        when(userRepository.findByUsername("luis"))
                .thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class,
                () -> enrollmentService.enroll("luis", 1L));
    }

    @Test
    void shouldThrowExceptionWhenCourseNotFound() {
        // Given
        when(enrollmentRepository.existsByUserUsernameAndCourseId("luis", 1L))
                .thenReturn(false);
        when(userRepository.findByUsername("luis"))
                .thenReturn(Optional.of(testUser));
        when(courseRepository.findById(1L))
                .thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class,
                () -> enrollmentService.enroll("luis", 1L));
    }

    @Test
    void shouldUnenrollUserSuccessfully() {
        // Given
        EnrollmentEntity enrollment = new EnrollmentEntity(testUser, testCourse);
        enrollment.setId(1L);

        when(enrollmentRepository.findByUserUsernameAndCourseId("luis", 1L))
                .thenReturn(Optional.of(enrollment));

        // When
        enrollmentService.unenroll("luis", 1L);

        // Then
        verify(enrollmentRepository, times(1)).delete(enrollment);
    }

    @Test
    void shouldThrowExceptionWhenUnenrollingNotEnrolledUser() {
        // Given
        when(enrollmentRepository.findByUserUsernameAndCourseId("luis", 1L))
                .thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class,
                () -> enrollmentService.unenroll("luis", 1L));

        verify(enrollmentRepository, never()).delete(any(EnrollmentEntity.class));
    }
}

