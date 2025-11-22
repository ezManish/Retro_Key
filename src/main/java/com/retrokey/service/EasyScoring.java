package com.retrokey.service;

public class EasyScoring implements ScoringStrategy {
    @Override
    public int calculateScore(boolean isCorrect, long timeTakenMillis, long maxTimeMillis) {
        if (!isCorrect) return -getPenalty();
        int baseScore = 10;
        int speedBonus = (int) ((maxTimeMillis - timeTakenMillis) / 1000); // 1 point per second saved
        return baseScore + Math.max(0, speedBonus);
    }

    @Override
    public int getPenalty() {
        return 2;
    }
}
