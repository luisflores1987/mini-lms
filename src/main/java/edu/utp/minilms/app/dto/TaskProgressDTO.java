package edu.utp.minilms.app.dto;

public class TaskProgressDTO {

    private Long taskId;
    private String title;
    private String description;
    private boolean completed;

    public TaskProgressDTO(Long taskId, String title, String description, boolean completed) {
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.completed = completed;
    }

    public Long getTaskId() { return taskId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public boolean isCompleted() { return completed; }

    public void setTaskId(Long taskId) { this.taskId = taskId; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}

