package edu.utp.miniLms.app.service;

import edu.utp.miniLms.app.model.jpa.TaskEntity;
import edu.utp.miniLms.app.model.jpa.UserEntity;
import edu.utp.miniLms.app.repository.TaskRepository;
import edu.utp.miniLms.app.repository.UserRepository;
import edu.utp.miniLms.app.repository.UserTaskProgressRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserTaskServiceTest {

    @Mock
    UserTaskProgressRepository progressRepository;

    @Mock
    TaskRepository taskRepository;

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserTaskService userTaskService;

    @Test
    void shouldCompleteTaskForUser() {

        when(progressRepository.findByUserUsernameAndTaskId("luis", 1L))
                .thenReturn(Optional.empty());

        when(userRepository.findByUsername("luis"))
                .thenReturn(Optional.of(new UserEntity()));

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(new TaskEntity()));

        userTaskService.completeTask("luis", 1L);

        verify(progressRepository).save(any());
    }
}
