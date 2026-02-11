package edu.utp.minilms.app.controller;

import edu.utp.minilms.app.dto.CourseRequest;
import edu.utp.minilms.app.dto.CourseResponse;
import edu.utp.minilms.app.model.jpa.TaskEntity;
import edu.utp.minilms.app.service.CourseService;
import edu.utp.minilms.app.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;
    private final TaskService taskService;

    public CourseController(CourseService courseService, TaskService taskService) {
        this.courseService = courseService;
        this.taskService = taskService;
    }

    @GetMapping
    public Page<CourseResponse> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return courseService.getAll(pageable);
    }

    @GetMapping("/{id}")
    public CourseResponse getById(@PathVariable Long id) {
        return courseService.getById(id);
    }

    @PostMapping
    public CourseResponse create(@Valid @RequestBody CourseRequest request) {
        return courseService.create(request);
    }

    @GetMapping("/{courseId}/tasks/{taskId}")
    public TaskEntity getTaskDetail(
            @PathVariable Long courseId,
            @PathVariable Long taskId
    ) {
        return taskService.getTaskDetail(courseId, taskId);
    }
}


