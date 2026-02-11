package edu.utp.minilms.app.repository;

import edu.utp.minilms.app.model.jpa.TaskEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<TaskEntity, Long> {

    List<TaskEntity> findByCourseId(Long courseId);

    Page<TaskEntity> findByCourseId(Long courseId, Pageable pageable);
}

