package hse.study.demo7;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {
    @Test void tokenContainsSubjectAndCanBeValidated() {
        JwtService service = new JwtService("local-demo-secret-key-which-is-at-least-32-bytes-long");
        String token = service.create("student");
        assertEquals("student", service.validateAndGetSubject(token));
    }
}
