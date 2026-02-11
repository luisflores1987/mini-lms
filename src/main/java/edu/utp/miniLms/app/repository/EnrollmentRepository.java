package edu.utp.miniLms.app.repository;

import edu.utp.miniLms.app.model.jpa.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<EnrollmentEntity, Long> {

    List<EnrollmentEntity> findByUserUsername(String username);

    boolean existsByUserUsernameAndCourseId(String username, Long courseId);

    void deleteByUserUsernameAndCourseId(String username, Long courseId);
}
