package ru.hse.quiz.web;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.Instant;
import java.util.List;

/** Всё, что приходит и уходит по HTTP. */
public final class Dto {

    private Dto() {
    }

    public record NewQuestion(
            @NotBlank @Size(max = 255) String text,
            @NotNull @Size(min = 2, max = 10) List<@NotBlank @Size(max = 255) String> options,
            @NotNull @Min(0) Integer correctOption) {
    }

    public record NewQuiz(
            @NotBlank @Size(max = 255) String title,
            @NotEmpty List<@NotNull @Valid NewQuestion> questions) {
    }

    public record Submission(@NotEmpty List<@NotNull @Min(0) Integer> answers) {
    }

    /** Вопрос для ученика: правильного ответа здесь нет. */
    public record QuestionView(String text, List<String> options) {
    }

    public record QuizView(Long id, String title, boolean open, List<QuestionView> questions) {
    }

    public record SubmitResult(int score, int total) {
    }

    public record StudentResult(String student, int score, int total,
                                List<Integer> wrongQuestions, Instant submittedAt) {
    }
}
