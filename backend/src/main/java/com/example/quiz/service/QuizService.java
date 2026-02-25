package com.example.quiz.service;

import com.example.quiz.dto.QuestionResult;
import com.example.quiz.dto.QuizResultResponse;
import com.example.quiz.dto.SubmitQuizRequest;
import com.example.quiz.dto.SubmitQuizResponse;
import com.example.quiz.entity.Question;
import com.example.quiz.entity.Quiz;
import com.example.quiz.repository.QuestionRepository;
import com.example.quiz.repository.QuizRepository;

import org.springframework.stereotype.Service;
import com.example.quiz.entity.QuizAttempt;
import com.example.quiz.entity.User;
import com.example.quiz.repository.QuizAttemptRepository;
import com.example.quiz.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;
import com.example.quiz.entity.StudentAnswer;
import com.example.quiz.repository.StudentAnswerRepository;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class QuizService {

    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;
    private final QuizAttemptRepository quizAttemptRepository;
    private final UserRepository userRepository;
    private final StudentAnswerRepository studentAnswerRepository;

    public QuizService(QuestionRepository questionRepository,
                   QuizRepository quizRepository,
                   QuizAttemptRepository quizAttemptRepository,
                   StudentAnswerRepository studentAnswerRepository,
                   UserRepository userRepository) {
    this.questionRepository = questionRepository;
    this.quizRepository = quizRepository;
    this.quizAttemptRepository = quizAttemptRepository;
    this.studentAnswerRepository = studentAnswerRepository;
    this.userRepository = userRepository;
}

    public SubmitQuizResponse submitQuiz(SubmitQuizRequest request) {

    // récupérer attempt
    QuizAttempt attempt = quizAttemptRepository.findById(request.getAttemptId())
            .orElseThrow(() -> new RuntimeException("Tentative introuvable"));

    Quiz quiz = attempt.getQuiz();

    // questions du quiz
    List<Question> questions = questionRepository.findByQuiz(quiz);

    int score = 0;
    int total = questions.size();

    Map<String, String> answers = request.getAnswers();

    // corriger + sauvegarder chaque réponse
    for (Question q : questions) {

        String studentAnswer = answers.get(String.valueOf(q.getId()));

        if (studentAnswer == null) continue;

        // correction
        boolean correct = studentAnswer.equalsIgnoreCase(q.getCorrectAnswer());
        if (correct) score++;

        // enregistrer la réponse
        StudentAnswer sa = new StudentAnswer();
        sa.setAttempt(attempt);
        sa.setQuestion(q);
        sa.setSelectedAnswer(studentAnswer);
        sa.setCorrect(correct);

        studentAnswerRepository.save(sa);
    }

    // calcul pourcentage
    double percentage = total == 0 ? 0 : ((double) score / total) * 100;

    // terminer tentative
    attempt.setScore(score);
    attempt.setEndTime(LocalDateTime.now());

    quizAttemptRepository.save(attempt);

    return new SubmitQuizResponse(score, total, percentage);
}

    public Long startQuiz(Long quizId) {

    // quiz
    Quiz quiz = quizRepository.findById(quizId)
            .orElseThrow(() -> new RuntimeException("Quiz introuvable"));

    // email connecté via JWT
    String email = SecurityContextHolder.getContext().getAuthentication().getName();

    // user
    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

    // attempt
    QuizAttempt attempt = new QuizAttempt();
    attempt.setQuiz(quiz);
    attempt.setStudent(user);

    attempt = quizAttemptRepository.save(attempt);

    return attempt.getId();
}



public QuizResultResponse getQuizResult(Long attemptId) {

    QuizAttempt attempt = quizAttemptRepository.findById(attemptId)
            .orElseThrow(() -> new RuntimeException("Tentative introuvable"));

    List<StudentAnswer> answers = studentAnswerRepository.findByAttempt_Id(attemptId);

    List<QuestionResult> questionResults = answers.stream().map(a ->
        new QuestionResult(
                a.getQuestion().getQuestionText(),
                a.getQuestion().getCorrectAnswer(),
                a.getSelectedAnswer(),
                a.getCorrect()
        )
).toList();

    int score = attempt.getScore();
    int total = answers.size();
    double percentage = (score * 100.0) / total;

    return new QuizResultResponse(score, total, percentage, questionResults);
}
}