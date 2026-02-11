package edu.utp.minilms.app.service;

import edu.utp.minilms.app.dto.CourseRequest;
import edu.utp.minilms.app.dto.CourseResponse;
import edu.utp.minilms.app.model.jpa.CourseEntity;
import edu.utp.minilms.app.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Page<CourseResponse> getAll(Pageable pageable) {
        return courseRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    public CourseResponse getById(Long id) {
        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));

        return mapToResponse(course);
    }

    public CourseResponse create(CourseRequest request) {
        CourseEntity entity = new CourseEntity();
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());

        return mapToResponse(courseRepository.save(entity));
    }

    private CourseResponse mapToResponse(CourseEntity entity) {
        CourseResponse resp = new CourseResponse();
        resp.setId(entity.getId());
        resp.setTitle(entity.getTitle());
        resp.setDescription(entity.getDescription());
        return resp;
    }
}
