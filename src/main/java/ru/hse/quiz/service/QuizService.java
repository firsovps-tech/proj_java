package ru.hse.quiz.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.hse.quiz.model.*;
import ru.hse.quiz.repo.AttemptRepository;
import ru.hse.quiz.repo.QuizRepository;
import ru.hse.quiz.repo.UserRepository;
import ru.hse.quiz.web.ApiException;
import ru.hse.quiz.web.Dto.*;

import java.util.List;
import java.util.stream.IntStream;

@Service
@Transactional
public class QuizService {

    private final QuizRepository quizzes;
    private final AttemptRepository attempts;
    private final UserRepository users;

    public QuizService(QuizRepository quizzes, AttemptRepository attempts, UserRepository users) {
        this.quizzes = quizzes;
        this.attempts = attempts;
        this.users = users;
    }

    public QuizView create(NewQuiz request, String username) {
        List<Question> questions = request.questions().stream().map(this::toQuestion).toList();
        Quiz quiz = quizzes.save(new Quiz(request.title(), user(username), questions));
        return toView(quiz);
    }

    @Transactional(readOnly = true)
    public QuizView get(Long id) {
        return toView(quizzes.findById(id).orElseThrow(this::notFound));
    }

    public SubmitResult submit(Long quizId, Submission request, String username) {
        Quiz quiz = quizzes.findByIdForUpdate(quizId).orElseThrow(this::notFound);
        AppUser student = user(username);

        // Правила предметной области
        if (!quiz.isOpen()) {
            throw new ApiException(HttpStatus.CONFLICT, "Тест закрыт, ответы больше не принимаются");
        }
        if (attempts.existsByQuizIdAndStudentId(quizId, student.getId())) {
            throw new ApiException(HttpStatus.CONFLICT, "Вы уже сдали этот тест");
        }

        List<Question> questions = quiz.getQuestions();
        List<Integer> answers = request.answers();
        if (answers.size() != questions.size()) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Нужно ответов: " + questions.size() + ", получено: " + answers.size());
        }
        for (int i = 0; i < answers.size(); i++) {
            if (answers.get(i) >= questions.get(i).getOptions().size()) {
                throw new ApiException(HttpStatus.BAD_REQUEST,
                        "В вопросе " + (i + 1) + " нет варианта " + answers.get(i));
            }
        }

        int score = questions.size() - wrongQuestions(questions, answers).size();
        attempts.save(new Attempt(quiz, student, answers, score));
        return new SubmitResult(score, questions.size());
    }

    public void close(Long quizId, String username) {
        Quiz quiz = quizzes.findByIdForUpdate(quizId).orElseThrow(this::notFound);
        checkOwner(quiz, username);
        quiz.close(); // изменение сохранится при завершении транзакции
    }

    @Transactional(readOnly = true)
    public List<StudentResult> results(Long quizId, String username) {
        Quiz quiz = quizzes.findById(quizId).orElseThrow(this::notFound);
        checkOwner(quiz, username);
        List<Question> questions = quiz.getQuestions();
        return attempts.findByQuizIdOrderBySubmittedAt(quizId).stream()
                .map(a -> new StudentResult(
                        a.getStudent().getUsername(),
                        a.getScore(),
                        questions.size(),
                        wrongQuestions(questions, a.getAnswers()),
                        a.getSubmittedAt()))
                .toList();
    }

    /** Номера вопросов (начиная с 1), на которые дан неверный ответ. */
    private List<Integer> wrongQuestions(List<Question> questions, List<Integer> answers) {
        return IntStream.range(0, questions.size())
                .filter(i -> answers.get(i) != questions.get(i).getCorrectOption())
                .mapToObj(i -> i + 1)
                .toList();
    }

    private Question toQuestion(NewQuestion q) {
        if (q.correctOption() >= q.options().size()) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "correctOption выходит за список вариантов: " + q.text());
        }
        return new Question(q.text(), q.options(), q.correctOption());
    }

    private QuizView toView(Quiz quiz) {
        List<QuestionView> questions = quiz.getQuestions().stream()
                .map(q -> new QuestionView(q.getText(), List.copyOf(q.getOptions())))
                .toList();
        return new QuizView(quiz.getId(), quiz.getTitle(), quiz.isOpen(), questions);
    }

    private void checkOwner(Quiz quiz, String username) {
        if (!quiz.getOwner().getUsername().equals(username)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Это тест другого преподавателя");
        }
    }

    private AppUser user(String username) {
        return users.findByUsername(username)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Пользователь не найден"));
    }

    private ApiException notFound() {
        return new ApiException(HttpStatus.NOT_FOUND, "Тест не найден");
    }
}
