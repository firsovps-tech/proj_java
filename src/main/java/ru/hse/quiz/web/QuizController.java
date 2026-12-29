package ru.hse.quiz.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.hse.quiz.service.QuizService;
import ru.hse.quiz.web.Dto.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QuizView create(@Valid @RequestBody NewQuiz request, Authentication auth) {
        return service.create(request, auth.getName());
    }

    @GetMapping("/{id}")
    public QuizView get(@PathVariable("id") Long id) {
        return service.get(id);
    }

    @PostMapping("/{id}/attempts")
    @ResponseStatus(HttpStatus.CREATED)
    public SubmitResult submit(@PathVariable("id") Long id,
                               @Valid @RequestBody Submission request,
                               Authentication auth) {
        return service.submit(id, request, auth.getName());
    }

    @PostMapping("/{id}/close")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void close(@PathVariable("id") Long id, Authentication auth) {
        service.close(id, auth.getName());
    }

    @GetMapping("/{id}/results")
    public List<StudentResult> results(@PathVariable("id") Long id, Authentication auth) {
        return service.results(id, auth.getName());
    }
}
