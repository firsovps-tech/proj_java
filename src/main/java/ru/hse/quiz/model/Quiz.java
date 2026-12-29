package ru.hse.quiz.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "quizzes")
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private AppUser owner;

    @Column(name = "is_open", nullable = false)
    private boolean open = true;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "quiz_id")
    @OrderColumn(name = "question_index")
    private List<Question> questions = new ArrayList<>();

    protected Quiz() {
    }

    public Quiz(String title, AppUser owner, List<Question> questions) {
        this.title = title;
        this.owner = owner;
        this.questions = new ArrayList<>(questions);
    }

    public void close() {
        this.open = false;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public AppUser getOwner() { return owner; }
    public boolean isOpen() { return open; }
    public List<Question> getQuestions() { return questions; }
}
