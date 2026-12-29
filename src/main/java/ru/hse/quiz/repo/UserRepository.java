package ru.hse.quiz.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hse.quiz.model.AppUser;

import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
}
