package edu.utp.miniLms.app.controller;

import edu.utp.miniLms.app.dto.UserTaskResponse;
import edu.utp.miniLms.app.service.UserTaskService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/me/tasks")
@RequiredArgsConstructor
public class MeTaskController {

    private final UserTaskService userTaskService;

    @GetMapping
    public ResponseEntity<List<UserTaskResponse>> myTasks(@RequestParam Long courseId,
                                                                Authentication authentication) {

        return ResponseEntity.ok(
                userTaskService.getMyTasks(authentication.getName(), courseId)
        );
    }

    @PostMapping("/{taskId}/complete")
    public ResponseEntity<Void> complete(@NotNull  @PathVariable Long taskId,
                                         Authentication authentication) {

        userTaskService.completeTask(authentication.getName(), taskId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{taskId}/complete")
    public ResponseEntity<Void> uncomplete(@NotNull @PathVariable Long taskId,
                                           Authentication authentication) {

        userTaskService.uncompleteTask(authentication.getName(), taskId);
        return ResponseEntity.noContent().build();
    }
}
