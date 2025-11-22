package com.retrokey.service;

public class MediumScoring implements ScoringStrategy {
    @Override
    public int calculateScore(boolean isCorrect, long timeTakenMillis, long maxTimeMillis) {
        if (!isCorrect) return -getPenalty();
        int baseScore = 15;
        int speedBonus = (int) ((maxTimeMillis - timeTakenMillis) / 500); // 2 points per second saved
        return baseScore + Math.max(0, speedBonus);
    }

    @Override
    public int getPenalty() {
        return 5;
    }
}
