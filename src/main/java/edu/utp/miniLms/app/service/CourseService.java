package edu.utp.miniLms.app.service;

import edu.utp.miniLms.app.dto.CourseResponse;
import edu.utp.miniLms.app.model.jpa.CourseEntity;
import edu.utp.miniLms.app.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public Page<CourseResponse> getAllCourses(Pageable pageable) {

        return courseRepository.findAll(pageable)
                .map(this::toDto);
    }

    public CourseResponse getCourse(Long id) {
        return courseRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
    }

    private CourseResponse toDto(CourseEntity entity) {
        return CourseResponse.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .instructor(entity.getInstructor())
                .durationHours(entity.getDurationHours())
                .build();
    }
}
