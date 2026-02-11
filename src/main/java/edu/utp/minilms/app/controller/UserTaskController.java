package edu.utp.minilms.app.controller;

import edu.utp.minilms.app.dto.TaskProgressDTO;
import edu.utp.minilms.app.service.UserTaskService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/me/tasks")
public class UserTaskController {

    private final UserTaskService userTaskService;

    public UserTaskController(UserTaskService userTaskService) {
        this.userTaskService = userTaskService;
    }

    @GetMapping
    public List<TaskProgressDTO> getTasksWithProgress(
            @RequestParam Long courseId,
            Authentication authentication
    ) {
        return userTaskService.getTasksWithProgress(
                authentication.getName(),
                courseId
        );
    }

    @PostMapping("/{taskId}/complete")
    public void completeTask(
            @PathVariable Long taskId,
            Authentication authentication
    ) {
        userTaskService.completeTask(authentication.getName(), taskId);
    }

    @DeleteMapping("/{taskId}/complete")
    public void uncompleteTask(
            @PathVariable Long taskId,
            Authentication authentication
    ) {
        userTaskService.uncompleteTask(authentication.getName(), taskId);
    }
}

