package com.retrokey.gui;

import com.retrokey.service.GameEngine;

import javax.swing.*;
import java.awt.*;

public class ResultPanel extends RetroBackgroundPanel {
    private MainFrame mainFrame;

    public ResultPanel(MainFrame mainFrame, GameEngine gameEngine) {
        super(new GridBagLayout());
        this.mainFrame = mainFrame; // Assign mainFrame
        // setBackground(RetroTheme.BACKGROUND_DARK);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JLabel titleLabel = new JLabel("GAME OVER", SwingConstants.CENTER);
        titleLabel.setFont(RetroTheme.TITLE_FONT);
        titleLabel.setForeground(Color.RED);
        gbc.gridy = 0;
        add(titleLabel, gbc);

        int totalAttempts = gameEngine.getTotalAttempts();
        int correct = gameEngine.getCorrectAnswers();
        int score = gameEngine.getTotalScore();
        double accuracy = totalAttempts > 0 ? (double) correct / totalAttempts * 100 : 0;

        addLabel("TOTAL ATTEMPTS: " + totalAttempts, gbc, 1);
        addLabel("CORRECT RESPONSES: " + correct, gbc, 2);
        addLabel("FINAL SCORE: " + score, gbc, 3);
        addLabel(String.format("ACCURACY: %.1f%%", accuracy), gbc, 4);

        String feedback;
        if (accuracy >= 80)
            feedback = "EXCELLENT REFLEXES!";
        else if (accuracy >= 50)
            feedback = "GOOD EFFORT!";
        else
            feedback = "KEEP PRACTICING!";

        JLabel feedbackLabel = new JLabel(feedback, SwingConstants.CENTER);
        feedbackLabel.setFont(RetroTheme.SUBTITLE_FONT);
        feedbackLabel.setForeground(RetroTheme.NEON_PINK);
        gbc.gridy = 5;
        add(feedbackLabel, gbc);

        JButton menuButton = new JButton("BACK TO MENU");
        RetroTheme.applyButtonStyling(menuButton);
        menuButton.addActionListener(e -> mainFrame.showPanel("MENU"));
        gbc.gridy = 6;
        add(menuButton, gbc);
    }

    private void addLabel(String text, GridBagConstraints gbc, int y) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(RetroTheme.TEXT_FONT);
        label.setForeground(RetroTheme.TEXT_WHITE);
        gbc.gridy = y;
        add(label, gbc);
    }
}
