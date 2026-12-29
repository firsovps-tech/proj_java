package hse.study.demo5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
public class Demo5Application {
    public static void main(String[] args) { SpringApplication.run(Demo5Application.class, args); }
}
