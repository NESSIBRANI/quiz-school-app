package com.example.quiz.dto;

import java.util.Map;

public class SubmitQuizRequest {

    private Long attemptId;

    // IMPORTANT : String et PAS Long
    private Map<String, String> answers;

    public Long getAttemptId() {
        return attemptId;
    }

    public void setAttemptId(Long attemptId) {
        this.attemptId = attemptId;
    }

    public Map<String, String> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<String, String> answers) {
        this.answers = answers;
    }
}