package edu.utp.miniLms.app.service;

import edu.utp.miniLms.app.dto.UserTaskResponse;
import edu.utp.miniLms.app.model.jpa.TaskEntity;
import edu.utp.miniLms.app.model.jpa.UserTaskProgressEntity;
import edu.utp.miniLms.app.repository.TaskRepository;
import edu.utp.miniLms.app.repository.UserRepository;
import edu.utp.miniLms.app.repository.UserTaskProgressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserTaskService {

    private final UserTaskProgressRepository progressRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<UserTaskResponse> getMyTasks(String username, Long courseId) {

        List<TaskEntity> tasks = taskRepository.findByCourseId(courseId);

        return tasks.stream().map(task -> {

            boolean completed = progressRepository
                    .findByUserUsernameAndTaskId(username, task.getId())
                    .map(UserTaskProgressEntity::isCompleted)
                    .orElse(false);

            return UserTaskResponse.builder()
                    .taskId(task.getId())
                    .title(task.getTitle())
                    .completed(completed)
                    .build();
        }).toList();
    }

    @Transactional
    public void completeTask(String username, Long taskId) {

        UserTaskProgressEntity progress = progressRepository
                .findByUserUsernameAndTaskId(username, taskId)
                .orElseGet(() -> {
                    UserTaskProgressEntity newProgress = new UserTaskProgressEntity();
                    newProgress.setUser(
                            userRepository.findByUsername(username).orElseThrow()
                    );
                    newProgress.setTask(
                            taskRepository.findById(taskId).orElseThrow()
                    );
                    return newProgress;
                });

        progress.setCompleted(true);
        progressRepository.save(progress);
    }

    @Transactional
    public void uncompleteTask(String username, Long taskId) {

        progressRepository.findByUserUsernameAndTaskId(username, taskId)
                .ifPresent(progress -> {
                    progress.setCompleted(false);
                    progressRepository.save(progress);
                });
    }
}
