package com.example.quiz.dto;

import java.util.List;

public class QuizResultResponse {

    private int score;
    private int totalQuestions;
    private double percentage;
    private List<QuestionResult> questions;

    public QuizResultResponse(int score, int totalQuestions, double percentage, List<QuestionResult> questions) {
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.percentage = percentage;
        this.questions = questions;
    }

    public int getScore() { return score; }
    public int getTotalQuestions() { return totalQuestions; }
    public double getPercentage() { return percentage; }
    public List<QuestionResult> getQuestions() { return questions; }
}