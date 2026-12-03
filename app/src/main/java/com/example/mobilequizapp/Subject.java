package com.example.mobilequizapp;

import java.util.List;

public class Subject {
    private final String name;
    private final String tagline;
    private final int imageResId;
    private final List<Question> questions;

    public Subject(String name, String tagline, int imageResId, List<Question> questions) {
        this.name = name;
        this.tagline = tagline;
        this.imageResId = imageResId;
        this.questions = questions;
    }

    public String getName() {
        return name;
    }

    public String getTagline() {
        return tagline;
    }

    public int getImageResId() {
        return imageResId;
    }

    public List<Question> getQuestions() {
        return questions;
    }
}