package com.normal.entity;

import java.util.List;

public class Question {
    private String question;
    private List<String> options;
    private int correct;

    // Default no-args constructor (Required by Spring/Jackson)
    public Question() {}

    // Parameterized constructor
    public Question(String question, List<String> options, int correct) {
        this.question = question;
        this.options = options;
        this.correct = correct;
    }

    // Getters and Setters (Required for JSON serialization)
    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }

    public int getCorrect() {
        return correct;
    }

    public void setCorrect(int correct) {
        this.correct = correct;
    }
}
