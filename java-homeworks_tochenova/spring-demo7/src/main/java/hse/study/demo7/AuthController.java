package hse.study.demo7;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class AuthController {
    private final JwtService jwtService;
    public AuthController(JwtService jwtService) { this.jwtService = jwtService; }

    @PostMapping("/auth/token")
    public Map<String, String> token(@RequestParam(defaultValue = "student") String login) {
        return Map.of("token", jwtService.create(login));
    }

    @GetMapping("/api/hello")
    public String hello() { return "Hello, authenticated user"; }
}
