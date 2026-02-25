package com.example.quiz;

import com.example.quiz.entity.Question;
import com.example.quiz.entity.Quiz;
import com.example.quiz.repository.QuestionRepository;
import com.example.quiz.repository.QuizRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(QuizRepository quizRepository,
                                   QuestionRepository questionRepository) {

        return args -> {

            // Si déjà des questions → ne rien faire
            if (questionRepository.count() > 0) {
                return;
            }

            // QUIZ 1
            Quiz quiz = new Quiz();
            quiz.setTitle("Math Quiz");
            quiz.setDescription("Petit quiz de math pour test");
            quizRepository.save(quiz);

            // QUESTION 1
            Question q1 = new Question();
            q1.setQuestionText("2 + 2 = ?");
            q1.setOptionA("3");
            q1.setOptionB("4");
            q1.setOptionC("5");
            q1.setOptionD("6");
            q1.setCorrectAnswer("B");
            q1.setQuiz(quiz);
            questionRepository.save(q1);

            // QUESTION 2
            Question q2 = new Question();
            q2.setQuestionText("5 * 3 = ?");
            q2.setOptionA("15");
            q2.setOptionB("10");
            q2.setOptionC("20");
            q2.setOptionD("8");
            q2.setCorrectAnswer("A");
            q2.setQuiz(quiz);
            questionRepository.save(q2);

            // QUIZ 2
            Quiz quiz2 = new Quiz();
            quiz2.setTitle("General Knowledge");
            quiz2.setDescription("Culture générale");
            quizRepository.save(quiz2);

            Question q3 = new Question();
            q3.setQuestionText("Capital of France?");
            q3.setOptionA("Paris");
            q3.setOptionB("London");
            q3.setOptionC("Rome");
            q3.setOptionD("Berlin");
            q3.setCorrectAnswer("A");
            q3.setQuiz(quiz2);
            questionRepository.save(q3);

            System.out.println("QUIZ DATA LOADED ✔");
        };
    }
}