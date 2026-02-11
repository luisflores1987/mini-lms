package edu.utp.minilms.app.model.jpa;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
public class CourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;
    private String instructor;
    private Integer durationHours;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TaskEntity> tasks = new ArrayList<>();

    public CourseEntity() {}

    public CourseEntity(String title, String description,
                        String instructor, Integer durationHours) {
        this.title = title;
        this.description = description;
        this.instructor = instructor;
        this.durationHours = durationHours;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getInstructor() { return instructor; }
    public Integer getDurationHours() { return durationHours; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public void setDurationHours(Integer durationHours) { this.durationHours = durationHours; }

    public List<TaskEntity> getTasks() { return tasks; }
    public void setTasks(List<TaskEntity> tasks) { this.tasks = tasks; }

    public void addTask(TaskEntity task) {
        tasks.add(task);
        task.setCourse(this);
    }

    public void removeTask(TaskEntity task) {
        tasks.remove(task);
        task.setCourse(null);
    }
}
