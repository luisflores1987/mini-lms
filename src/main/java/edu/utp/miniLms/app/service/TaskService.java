package edu.utp.miniLms.app.service;

import edu.utp.miniLms.app.dto.TaskResponse;
import edu.utp.miniLms.app.model.jpa.TaskEntity;
import edu.utp.miniLms.app.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<TaskResponse> findByCourseId(Long courseId) {
        return taskRepository.findByCourseId(courseId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    public TaskResponse findByIdAndCourse(Long courseId, Long taskId) {
        return taskRepository.findById(taskId)
                .filter(task -> task.getCourse().getId().equals(courseId))
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
    }

    private TaskResponse toDto(TaskEntity entity) {
        return TaskResponse.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .build();
    }
}
