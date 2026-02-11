package edu.utp.miniLms.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class UserTaskResponse {
    private Long taskId;
    private String title;
    private boolean completed;
}
