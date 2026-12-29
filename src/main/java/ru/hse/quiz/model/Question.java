package ru.hse.quiz.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String text;

    @ElementCollection
    @CollectionTable(name = "question_options", joinColumns = @JoinColumn(name = "question_id"))
    @OrderColumn(name = "option_index")
    @Column(name = "option_text", nullable = false)
    private List<String> options = new ArrayList<>();

    /** Номер правильного варианта, начиная с 0. */
    @Column(nullable = false)
    private int correctOption;

    protected Question() {
    }

    public Question(String text, List<String> options, int correctOption) {
        this.text = text;
        this.options = new ArrayList<>(options);
        this.correctOption = correctOption;
    }

    public String getText() { return text; }
    public List<String> getOptions() { return options; }
    public int getCorrectOption() { return correctOption; }
}
