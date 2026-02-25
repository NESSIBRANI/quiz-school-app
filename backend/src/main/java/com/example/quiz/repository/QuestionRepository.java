package com.example.quiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.quiz.entity.Question;
import com.example.quiz.entity.Quiz;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    // ✔ meilleure version
    List<Question> findByQuiz(Quiz quiz);

}