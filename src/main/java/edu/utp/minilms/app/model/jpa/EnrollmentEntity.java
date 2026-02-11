package edu.utp.minilms.app.model.jpa;

import jakarta.persistence.*;

@Entity
@Table(
    name = "enrollments",
    uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "course_id"})
)
public class EnrollmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UserEntity user;

    @ManyToOne
    private CourseEntity course;

    public EnrollmentEntity() {}

    public EnrollmentEntity(UserEntity user, CourseEntity course) {
        this.user = user;
        this.course = course;
    }

    public Long getId() { return id; }
    public UserEntity getUser() { return user; }
    public CourseEntity getCourse() { return course; }

    public void setId(Long id) { this.id = id; }
    public void setUser(UserEntity user) { this.user = user; }
    public void setCourse(CourseEntity course) { this.course = course; }
}

