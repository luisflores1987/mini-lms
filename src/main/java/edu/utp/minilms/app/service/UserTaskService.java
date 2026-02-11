package edu.utp.minilms.app.service;

import edu.utp.minilms.app.dto.TaskProgressDTO;
import edu.utp.minilms.app.model.jpa.TaskEntity;
import edu.utp.minilms.app.model.jpa.UserEntity;
import edu.utp.minilms.app.model.jpa.UserTaskProgressEntity;
import edu.utp.minilms.app.repository.TaskRepository;
import edu.utp.minilms.app.repository.UserRepository;
import edu.utp.minilms.app.repository.UserTaskProgressRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserTaskService {

    private final UserTaskProgressRepository userTaskProgressRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public UserTaskService(UserTaskProgressRepository userTaskProgressRepository,
                          TaskRepository taskRepository,
                          UserRepository userRepository) {
        this.userTaskProgressRepository = userTaskProgressRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public List<TaskProgressDTO> getTasksWithProgress(String username, Long courseId) {
        // Obtener todas las tareas del curso
        List<TaskEntity> allTasks = taskRepository.findByCourseId(courseId);

        // Obtener progreso del usuario en ese curso
        List<UserTaskProgressEntity> userProgress = userTaskProgressRepository
                .findByUsernameAndCourseId(username, courseId);

        // Crear mapa de progreso por tarea
        var progressMap = userProgress.stream()
                .collect(java.util.stream.Collectors.toMap(
                        p -> p.getTask().getId(),
                        UserTaskProgressEntity::isCompleted
                ));

        // Mapear tareas a DTOs con progreso
        return allTasks.stream()
                .map(task -> new TaskProgressDTO(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        progressMap.getOrDefault(task.getId(), false)
                ))
                .toList();
    }

    @Transactional
    public void completeTask(String username, Long taskId) {
        TaskEntity task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Buscar o crear registro de progreso
        UserTaskProgressEntity progress = userTaskProgressRepository
                .findByUserUsernameAndTaskId(username, taskId)
                .orElse(new UserTaskProgressEntity(user, task, false));

        progress.setCompleted(true);
        userTaskProgressRepository.save(progress);
    }

    @Transactional
    public void uncompleteTask(String username, Long taskId) {
        UserTaskProgressEntity progress = userTaskProgressRepository
                .findByUserUsernameAndTaskId(username, taskId)
                .orElseThrow(() -> new RuntimeException("Progreso no encontrado"));

        progress.setCompleted(false);
        userTaskProgressRepository.save(progress);
    }
}

