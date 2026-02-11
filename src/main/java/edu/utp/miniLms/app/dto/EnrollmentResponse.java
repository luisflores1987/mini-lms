package edu.utp.miniLms.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class EnrollmentResponse {
    private Long courseId;
    private String title;
    private String instructor;
}
