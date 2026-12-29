package ru.hse.quiz.model;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "attempts",
        uniqueConstraints = @UniqueConstraint(columnNames = {"quiz_id", "student_id"}))
public class Attempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id")
    private AppUser student;

    @ElementCollection
    @CollectionTable(name = "attempt_answers", joinColumns = @JoinColumn(name = "attempt_id"))
    @OrderColumn(name = "question_index")
    @Column(name = "chosen_option", nullable = false)
    private List<Integer> answers = new ArrayList<>();

    @Column(nullable = false)
    private int score;

    @Column(nullable = false)
    private Instant submittedAt;

    protected Attempt() {
    }

    public Attempt(Quiz quiz, AppUser student, List<Integer> answers, int score) {
        this.quiz = quiz;
        this.student = student;
        this.answers = new ArrayList<>(answers);
        this.score = score;
        this.submittedAt = Instant.now();
    }

    public AppUser getStudent() { return student; }
    public List<Integer> getAnswers() { return answers; }
    public int getScore() { return score; }
    public Instant getSubmittedAt() { return submittedAt; }
}
