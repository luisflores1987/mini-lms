package edu.utp.minilms.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CourseRequest {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 255)
    private String title;

    @Size(max = 1000)
    private String description;

    public CourseRequest() {}

    public CourseRequest(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

