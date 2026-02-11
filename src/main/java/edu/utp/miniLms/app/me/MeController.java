package edu.utp.miniLms.app.me;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/me")
public class MeController {

    @GetMapping("/profile")
    public String profile(Authentication authentication) {
        return "Usuario autenticado: " + authentication.getName();
    }
}
