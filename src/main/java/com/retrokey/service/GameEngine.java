package com.retrokey.service;

import com.retrokey.dao.GameResultDAO;
import com.retrokey.dao.WordDAO;
import com.retrokey.model.GameResult;
import com.retrokey.model.Player;
import com.retrokey.model.Word;

import java.util.List;
import java.util.Random;

public class GameEngine {
    private Player currentPlayer;
    private int totalScore;
    private int correctAnswers;
    private int totalAttempts;
    private WordDAO wordDAO;
    private GameResultDAO gameResultDAO;
    private ScoringStrategy scoringStrategy;
    private Word.Difficulty currentDifficulty;
    private Random random;
    private boolean dynamicDifficulty = true;

    public GameEngine(Player player) {
        this.currentPlayer = player;
        this.wordDAO = new WordDAO();
        this.gameResultDAO = new GameResultDAO();
        this.random = new Random();
        this.totalScore = 0;
        this.correctAnswers = 0;
        this.totalAttempts = 0;
        setDifficulty(Word.Difficulty.EASY); // Default start
    }

    public void setFixedDifficulty(Word.Difficulty difficulty) {
        this.dynamicDifficulty = false;
        setDifficulty(difficulty);
    }

    public void setDifficulty(Word.Difficulty difficulty) {
        this.currentDifficulty = difficulty;
        switch (difficulty) {
            case EASY:
                this.scoringStrategy = new EasyScoring();
                break;
            case MEDIUM:
                this.scoringStrategy = new MediumScoring();
                break;
            case HARD:
                this.scoringStrategy = new HardScoring();
                break;
        }
    }

    public Word getNextWord() {
        List<Word> words = wordDAO.getWordsByDifficulty(currentDifficulty);
        if (words.isEmpty())
            return null;
        return words.get(random.nextInt(words.size()));
    }

    public boolean processInput(Word word, String userInput, long timeTakenMillis, long maxTimeMillis) {
        totalAttempts++;
        String reversedWord = new StringBuilder(word.getText()).reverse().toString();
        boolean isCorrect = reversedWord.equalsIgnoreCase(userInput);

        if (isCorrect) {
            correctAnswers++;
        }

        int roundScore = scoringStrategy.calculateScore(isCorrect, timeTakenMillis, maxTimeMillis);
        totalScore += roundScore;

        if (dynamicDifficulty) {
            updateDifficulty();
        }

        return isCorrect;
    }

    private void updateDifficulty() {
        if (totalScore < 300) {
            if (currentDifficulty != Word.Difficulty.EASY)
                setDifficulty(Word.Difficulty.EASY);
        } else if (totalScore < 1500) {
            if (currentDifficulty != Word.Difficulty.MEDIUM)
                setDifficulty(Word.Difficulty.MEDIUM);
        } else {
            if (currentDifficulty != Word.Difficulty.HARD)
                setDifficulty(Word.Difficulty.HARD);
        }
    }

    public void endGame() {
        double accuracy = totalAttempts > 0 ? (double) correctAnswers / totalAttempts * 100 : 0;
        GameResult result = new GameResult(currentPlayer.getId(), totalScore, accuracy);
        gameResultDAO.saveGameResult(result);
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getTotalAttempts() {
        return totalAttempts;
    }

    public Word.Difficulty getCurrentDifficulty() {
        return currentDifficulty;
    }
}
