package com.example.quiz.dto;

public class QuestionResult {

    private String question;
    private String correctAnswer;
    private String studentAnswer;
    private boolean correct;

    public QuestionResult(String question, String correctAnswer, String studentAnswer, boolean correct) {
        this.question = question;
        this.correctAnswer = correctAnswer;
        this.studentAnswer = studentAnswer;
        this.correct = correct;
    }

    public String getQuestion() { return question; }
    public String getCorrectAnswer() { return correctAnswer; }
    public String getStudentAnswer() { return studentAnswer; }
    public boolean isCorrect() { return correct; }
}