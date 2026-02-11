package edu.utp.minilms.app.service;

import edu.utp.minilms.app.dto.TaskProgressDTO;
import edu.utp.minilms.app.model.jpa.CourseEntity;
import edu.utp.minilms.app.model.jpa.TaskEntity;
import edu.utp.minilms.app.model.jpa.UserEntity;
import edu.utp.minilms.app.model.jpa.UserTaskProgressEntity;
import edu.utp.minilms.app.repository.TaskRepository;
import edu.utp.minilms.app.repository.UserRepository;
import edu.utp.minilms.app.repository.UserTaskProgressRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserTaskServiceTest {

    @Mock
    private UserTaskProgressRepository userTaskProgressRepository;

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserTaskService userTaskService;

    private UserEntity testUser;
    private CourseEntity testCourse;
    private TaskEntity testTask1;
    private TaskEntity testTask2;

    @BeforeEach
    void setUp() {
        testUser = new UserEntity("luis", "password123", "USER");
        testUser.setId(1L);

        testCourse = new CourseEntity();
        testCourse.setId(1L);
        testCourse.setTitle("Test Course");

        testTask1 = new TaskEntity("Task 1", "Description 1", testCourse);
        testTask1.setId(1L);

        testTask2 = new TaskEntity("Task 2", "Description 2", testCourse);
        testTask2.setId(2L);
    }

    @Test
    void shouldGetTasksWithProgressEmpty() {
        // Given
        when(taskRepository.findByCourseId(1L))
                .thenReturn(List.of(testTask1, testTask2));
        when(userTaskProgressRepository.findByUsernameAndCourseId("luis", 1L))
                .thenReturn(List.of());

        // When
        List<TaskProgressDTO> result = userTaskService.getTasksWithProgress("luis", 1L);

        // Then
        assertEquals(2, result.size());
        assertTrue(result.stream().noneMatch(TaskProgressDTO::isCompleted));
    }

    @Test
    void shouldGetTasksWithProgressPartial() {
        // Given
        UserTaskProgressEntity progress = new UserTaskProgressEntity(testUser, testTask1, true);
        progress.setId(1L);

        when(taskRepository.findByCourseId(1L))
                .thenReturn(List.of(testTask1, testTask2));
        when(userTaskProgressRepository.findByUsernameAndCourseId("luis", 1L))
                .thenReturn(List.of(progress));

        // When
        List<TaskProgressDTO> result = userTaskService.getTasksWithProgress("luis", 1L);

        // Then
        assertEquals(2, result.size());
        assertTrue(result.get(0).isCompleted());
        assertFalse(result.get(1).isCompleted());
    }

    @Test
    void shouldCompleteTaskSuccessfully() {
        // Given
        when(taskRepository.findById(1L)).thenReturn(Optional.of(testTask1));
        when(userRepository.findByUsername("luis")).thenReturn(Optional.of(testUser));
        when(userTaskProgressRepository.findByUserUsernameAndTaskId("luis", 1L))
                .thenReturn(Optional.empty());

        // When
        userTaskService.completeTask("luis", 1L);

        // Then
        verify(userTaskProgressRepository, times(1)).save(any(UserTaskProgressEntity.class));
    }

    @Test
    void shouldUpdateCompleteTask() {
        // Given
        UserTaskProgressEntity progress = new UserTaskProgressEntity(testUser, testTask1, false);
        progress.setId(1L);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(testTask1));
        when(userRepository.findByUsername("luis")).thenReturn(Optional.of(testUser));
        when(userTaskProgressRepository.findByUserUsernameAndTaskId("luis", 1L))
                .thenReturn(Optional.of(progress));

        // When
        userTaskService.completeTask("luis", 1L);

        // Then
        verify(userTaskProgressRepository, times(1)).save(any(UserTaskProgressEntity.class));
        assertTrue(progress.isCompleted());
    }

    @Test
    void shouldUncompleteTaskSuccessfully() {
        // Given
        UserTaskProgressEntity progress = new UserTaskProgressEntity(testUser, testTask1, true);
        progress.setId(1L);

        when(userTaskProgressRepository.findByUserUsernameAndTaskId("luis", 1L))
                .thenReturn(Optional.of(progress));

        // When
        userTaskService.uncompleteTask("luis", 1L);

        // Then
        assertFalse(progress.isCompleted());
        verify(userTaskProgressRepository, times(1)).save(progress);
    }

    @Test
    void shouldThrowExceptionWhenUncompleteTaskNotFound() {
        // Given
        when(userTaskProgressRepository.findByUserUsernameAndTaskId("luis", 999L))
                .thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class,
                () -> userTaskService.uncompleteTask("luis", 999L));
    }
}

