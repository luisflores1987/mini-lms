package edu.utp.minilms.app.service;

import edu.utp.minilms.app.model.jpa.TaskEntity;
import edu.utp.minilms.app.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Page<TaskEntity> findByCourse(Long courseId, Pageable pageable) {
        return taskRepository.findByCourseId(courseId, pageable);
    }

    public TaskEntity getTaskDetail(Long courseId, Long taskId) {
        TaskEntity task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        if (!task.getCourse().getId().equals(courseId)) {
            throw new RuntimeException("La tarea no pertenece a este curso");
        }

        return task;
    }
}

