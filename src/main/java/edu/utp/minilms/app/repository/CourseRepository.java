package edu.utp.minilms.app.repository;

import edu.utp.minilms.app.model.jpa.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<CourseEntity, Long> {
}

