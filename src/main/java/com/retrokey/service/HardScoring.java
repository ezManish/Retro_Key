package com.retrokey.service;

public class HardScoring implements ScoringStrategy {
    @Override
    public int calculateScore(boolean isCorrect, long timeTakenMillis, long maxTimeMillis) {
        if (!isCorrect) return -getPenalty();
        int baseScore = 20;
        int speedBonus = (int) ((maxTimeMillis - timeTakenMillis) / 250); // 4 points per second saved
        return baseScore + Math.max(0, speedBonus);
    }

    @Override
    public int getPenalty() {
        return 10;
    }
}
