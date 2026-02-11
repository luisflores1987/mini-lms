package edu.utp.miniLms.app.controller;

import edu.utp.miniLms.app.dto.CourseResponse;
import edu.utp.miniLms.app.service.CourseService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public Page<CourseResponse> getAllCourses(Pageable pageable) {
        return courseService.getAllCourses(pageable);
    }

    @GetMapping("/{id}")
    public CourseResponse getCourseById(@NotNull @PathVariable Long id) {
        return courseService.getCourse(id);
    }
}
