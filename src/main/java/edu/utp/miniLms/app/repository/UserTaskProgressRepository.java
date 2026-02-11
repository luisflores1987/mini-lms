package edu.utp.miniLms.app.repository;

import edu.utp.miniLms.app.model.jpa.UserTaskProgressEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserTaskProgressRepository extends JpaRepository<UserTaskProgressEntity, Long> {

    Optional<UserTaskProgressEntity> findByUserUsernameAndTaskId(String username, Long taskId);

    List<UserTaskProgressEntity> findByUserUsernameAndTaskCourseId(String username, Long courseId);
}
