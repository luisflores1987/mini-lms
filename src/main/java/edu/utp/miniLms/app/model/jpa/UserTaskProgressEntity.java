package edu.utp.miniLms.app.model.jpa;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "user_task_progress",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "task_id"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserTaskProgressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "task_id", nullable = false)
    private TaskEntity task;

    private boolean completed;
}
