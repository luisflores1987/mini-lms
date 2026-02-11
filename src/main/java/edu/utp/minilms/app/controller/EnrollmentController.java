package edu.utp.minilms.app.controller;

import edu.utp.minilms.app.model.jpa.CourseEntity;
import edu.utp.minilms.app.service.EnrollmentService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/me/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public List<CourseEntity> getMyEnrollments(Authentication authentication) {
        return enrollmentService.getMyEnrollments(authentication.getName());
    }

    @PostMapping("/{courseId}")
    public void enroll(@PathVariable Long courseId,
                       Authentication authentication) {
        enrollmentService.enroll(authentication.getName(), courseId);
    }

    @DeleteMapping("/{courseId}")
    public void unenroll(@PathVariable Long courseId,
                         Authentication authentication) {
        enrollmentService.unenroll(authentication.getName(), courseId);
    }
}

