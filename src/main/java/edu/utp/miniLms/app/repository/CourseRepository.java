package edu.utp.miniLms.app.repository;

import edu.utp.miniLms.app.model.jpa.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<CourseEntity, Long> {
}
