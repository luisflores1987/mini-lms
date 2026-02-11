package edu.utp.minilms.app.model.jpa;

import jakarta.persistence.*;

@Entity
@Table(
    name = "user_task_progress",
    uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "task_id"})
)
public class UserTaskProgressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UserEntity user;

    @ManyToOne
    private TaskEntity task;

    private boolean completed;

    public UserTaskProgressEntity() {}

    public UserTaskProgressEntity(UserEntity user, TaskEntity task, boolean completed) {
        this.user = user;
        this.task = task;
        this.completed = completed;
    }

    public Long getId() { return id; }
    public UserEntity getUser() { return user; }
    public TaskEntity getTask() { return task; }
    public boolean isCompleted() { return completed; }

    public void setId(Long id) { this.id = id; }
    public void setUser(UserEntity user) { this.user = user; }
    public void setTask(TaskEntity task) { this.task = task; }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}

