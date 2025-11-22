package com.retrokey.model;

public class Word {
    private int id;
    private String text;
    private Difficulty difficulty;

    public enum Difficulty {
        EASY, MEDIUM, HARD
    }

    public Word(int id, String text, Difficulty difficulty) {
        this.id = id;
        this.text = text;
        this.difficulty = difficulty;
    }

    public Word(String text, Difficulty difficulty) {
        this.text = text;
        this.difficulty = difficulty;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public Difficulty getDifficulty() { return difficulty; }
    public void setDifficulty(Difficulty difficulty) { this.difficulty = difficulty; }
}
