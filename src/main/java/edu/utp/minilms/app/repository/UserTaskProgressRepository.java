package edu.utp.minilms.app.repository;

import edu.utp.minilms.app.model.jpa.UserTaskProgressEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserTaskProgressRepository
        extends JpaRepository<UserTaskProgressEntity, Long> {

    Optional<UserTaskProgressEntity>
    findByUserUsernameAndTaskId(String username, Long taskId);

    @Query("SELECT u FROM UserTaskProgressEntity u " +
           "WHERE u.user.username = :username AND u.task.course.id = :courseId")
    List<UserTaskProgressEntity> findByUsernameAndCourseId(String username, Long courseId);
}

