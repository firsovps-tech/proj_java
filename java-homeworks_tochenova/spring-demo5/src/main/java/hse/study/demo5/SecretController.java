package hse.study.demo5;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.core.parameters.P;

@RestController
public class SecretController {

    @GetMapping("/api/secret")
    @PreAuthorize("hasRole('ADMIN')")
    public String secret() {
        return "Secret information";
    }

    @GetMapping("/api/profile/{login}")
    @PreAuthorize("#login == authentication.name")
    public String profile(@PathVariable("login") @P("login") String login) {
        return "Profile: " + login;
    }
}
