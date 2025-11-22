package com.retrokey.service;

public interface ScoringStrategy {
    int calculateScore(boolean isCorrect, long timeTakenMillis, long maxTimeMillis);
    int getPenalty();
}
