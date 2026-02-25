package com.example.quiz.controller;

import com.example.quiz.dto.SubmitQuizRequest;
import com.example.quiz.dto.SubmitQuizResponse;
import com.example.quiz.entity.Quiz;
import com.example.quiz.repository.QuizRepository;
import com.example.quiz.service.QuizService;

import org.springframework.web.bind.annotation.*;

import com.example.quiz.dto.QuizResultResponse;
import com.example.quiz.dto.StartQuizResponse;
import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@CrossOrigin(origins = "*")
public class QuizController {

    private final QuizService quizService;
    private final QuizRepository quizRepository;

    public QuizController(QuizService quizService, QuizRepository quizRepository) {
        this.quizService = quizService;
        this.quizRepository = quizRepository;
    }

    // 🔥 liste des quiz (page d'accueil étudiant)
    @GetMapping
    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    // 🔥 détail d’un quiz
    @GetMapping("/{id}")
    public Quiz getQuiz(@PathVariable Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz introuvable"));
    }

    // 🔥 soumission des réponses
    @PostMapping("/submit")
    public SubmitQuizResponse submitQuiz(@RequestBody SubmitQuizRequest request) {
        return quizService.submitQuiz(request);
    }

    @PostMapping("/{quizId}/start")
public StartQuizResponse startQuiz(@PathVariable Long quizId) {
    Long attemptId = quizService.startQuiz(quizId);
    return new StartQuizResponse(attemptId);
}

@GetMapping("/result/{attemptId}")
public QuizResultResponse getResult(@PathVariable Long attemptId) {
    return quizService.getQuizResult(attemptId);
}
}