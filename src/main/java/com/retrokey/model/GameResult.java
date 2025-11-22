package com.retrokey.model;

import java.sql.Timestamp;

public class GameResult {
    private int id;
    private int playerId;
    private int score;
    private double accuracy;
    private Timestamp playedAt;

    public GameResult(int id, int playerId, int score, double accuracy, Timestamp playedAt) {
        this.id = id;
        this.playerId = playerId;
        this.score = score;
        this.accuracy = accuracy;
        this.playedAt = playedAt;
    }

    public GameResult(int playerId, int score, double accuracy) {
        this.playerId = playerId;
        this.score = score;
        this.accuracy = accuracy;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getPlayerId() { return playerId; }
    public void setPlayerId(int playerId) { this.playerId = playerId; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public double getAccuracy() { return accuracy; }
    public void setAccuracy(double accuracy) { this.accuracy = accuracy; }

    public Timestamp getPlayedAt() { return playedAt; }
    public void setPlayedAt(Timestamp playedAt) { this.playedAt = playedAt; }
}
