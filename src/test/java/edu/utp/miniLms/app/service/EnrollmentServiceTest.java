package edu.utp.miniLms.app.service;

import edu.utp.miniLms.app.model.jpa.CourseEntity;
import edu.utp.miniLms.app.model.jpa.UserEntity;
import edu.utp.miniLms.app.repository.CourseRepository;
import edu.utp.miniLms.app.repository.EnrollmentRepository;
import edu.utp.miniLms.app.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    @Mock
    EnrollmentRepository enrollmentRepository;

    @Mock
    CourseRepository courseRepository;

    @Mock
    UserRepository userRepository;

    @InjectMocks
    EnrollmentService enrollmentService;

    @Test
    void shouldEnrollSuccessfully() {

        when(enrollmentRepository.existsByUserUsernameAndCourseId("luis", 1L))
                .thenReturn(false);

        when(userRepository.findByUsername("luis"))
                .thenReturn(Optional.of(new UserEntity()));

        when(courseRepository.findById(1L))
                .thenReturn(Optional.of(new CourseEntity()));

        enrollmentService.enroll("luis", 1L);

        verify(enrollmentRepository, times(1)).save(any());
    }

    @Test
    void shouldThrowWhenAlreadyEnrolled() {

        when(enrollmentRepository.existsByUserUsernameAndCourseId("luis", 1L))
                .thenReturn(true);

        assertThrows(IllegalStateException.class,
                () -> enrollmentService.enroll("luis", 1L));
    }
}
