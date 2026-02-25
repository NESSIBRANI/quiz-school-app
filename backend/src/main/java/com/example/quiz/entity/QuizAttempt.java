package com.example.quiz.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "quiz_attempts")
public class QuizAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // étudiant
    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    // quiz
    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    // 🔥 CORRECTION ICI
    @Column(nullable = false)
    private int score;

    public QuizAttempt() {
        this.startTime = LocalDateTime.now();
        this.score = 0;
    }

    public Long getId() { return id; }

    public User getStudent() { return student; }
    public void setStudent(User student) { this.student = student; }

    public Quiz getQuiz() { return quiz; }
    public void setQuiz(Quiz quiz) { this.quiz = quiz; }

    public LocalDateTime getStartTime() { return startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    // ✔ maintenant int
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
}