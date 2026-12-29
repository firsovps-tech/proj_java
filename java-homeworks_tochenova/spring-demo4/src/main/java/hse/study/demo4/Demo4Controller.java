package hse.study.demo4;

import org.springframework.web.bind.annotation.*;

@RestController
public class Demo4Controller {
    @GetMapping("/api/hello") public String hello() { return "Hello from demo4"; }
}
