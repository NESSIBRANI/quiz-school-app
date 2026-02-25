package com.example.quiz.dto;

public class StartQuizResponse {
    private Long attemptId;

    public StartQuizResponse(Long attemptId) {
        this.attemptId = attemptId;
    }

    public Long getAttemptId() {
        return attemptId;
    }

    public void setAttemptId(Long attemptId) {
        this.attemptId = attemptId;
    }
}