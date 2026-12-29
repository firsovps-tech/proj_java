package ru.hse.quiz.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.hse.quiz.model.AppUser;
import ru.hse.quiz.model.Role;
import ru.hse.quiz.repo.UserRepository;

/** Демонстрационные учётные записи. Создаются один раз. */
@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository users;
    private final PasswordEncoder encoder;

    public DataInitializer(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        create("teacher", "teacher123", Role.TEACHER);
        create("teacher2", "teacher123", Role.TEACHER);
        create("student1", "student123", Role.STUDENT);
        create("student2", "student123", Role.STUDENT);
        create("student3", "student123", Role.STUDENT);
    }

    private void create(String username, String password, Role role) {
        if (users.findByUsername(username).isEmpty()) {
            users.save(new AppUser(username, encoder.encode(password), role));
        }
    }
}
