package edu.utp.miniLms.app.controller;

import edu.utp.miniLms.app.dto.EnrollmentResponse;
import edu.utp.miniLms.app.service.EnrollmentService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/me/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @GetMapping
    public ResponseEntity<List<EnrollmentResponse>> myEnrollments(Authentication authentication) {

        String username = authentication.getName();

        return ResponseEntity.ok(
                enrollmentService.getMyCourses(username)
        );
    }

    @PostMapping("/{courseId}")
    public ResponseEntity<Void> enroll(@NotNull  @PathVariable Long courseId,
                                       Authentication authentication) {

        enrollmentService.enroll(authentication.getName(), courseId);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{courseId}")
    public ResponseEntity<Void> unenroll(@NotNull @PathVariable Long courseId,
                                         Authentication authentication) {

        enrollmentService.unenroll(authentication.getName(), courseId);

        return ResponseEntity.noContent().build();
    }
}
