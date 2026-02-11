package edu.utp.miniLms.app.repository;

import edu.utp.miniLms.app.model.jpa.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Long> {

    List<TaskEntity> findByCourseId(Long courseId);
}
