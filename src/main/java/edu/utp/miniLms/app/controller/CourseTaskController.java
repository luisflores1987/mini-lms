package edu.utp.miniLms.app.controller;

import edu.utp.miniLms.app.dto.TaskResponse;
import edu.utp.miniLms.app.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses/{courseId}/tasks")
@RequiredArgsConstructor
public class CourseTaskController {

    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<List<TaskResponse>> listTasks(@PathVariable Long courseId) {
        return ResponseEntity.ok(
                taskService.findByCourseId(courseId)
        );
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponse> getTask(@PathVariable Long courseId,
                                              @PathVariable Long taskId) {

        return ResponseEntity.ok(taskService.findByIdAndCourse(courseId, taskId));
    }
}
