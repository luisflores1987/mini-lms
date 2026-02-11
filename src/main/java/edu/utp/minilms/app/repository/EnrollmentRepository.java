package edu.utp.minilms.app.repository;

import edu.utp.minilms.app.model.jpa.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<EnrollmentEntity, Long> {

    List<EnrollmentEntity> findByUserUsername(String username);

    Optional<EnrollmentEntity> findByUserUsernameAndCourseId(String username, Long courseId);

    boolean existsByUserUsernameAndCourseId(String username, Long courseId);

    void deleteByUserUsernameAndCourseId(String username, Long courseId);
}

