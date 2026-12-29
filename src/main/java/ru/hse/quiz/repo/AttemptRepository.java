package ru.hse.quiz.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hse.quiz.model.Attempt;

import java.util.List;

public interface AttemptRepository extends JpaRepository<Attempt, Long> {
    boolean existsByQuizIdAndStudentId(Long quizId, Long studentId);

    List<Attempt> findByQuizIdOrderBySubmittedAt(Long quizId);
}
