package edu.utp.miniLms.app.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRequest {

    @NotBlank(message = "Username es obligatorio")
    @Size(min = 3, max = 50)
    private String username;

    @NotBlank(message = "Password es obligatorio")
    private String password;
}
