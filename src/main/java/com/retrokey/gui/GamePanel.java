package com.retrokey.gui;

import com.retrokey.model.Word;
import com.retrokey.service.GameEngine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GamePanel extends RetroBackgroundPanel {
    private MainFrame mainFrame;
    private GameEngine gameEngine;
    private JLabel wordLabel;
    private JTextField inputField;
    private JLabel timerLabel;
    private JLabel scoreLabel;
    private Timer gameTimer;
    private Timer wordDisplayTimer;
    private long startTime;
    private long maxTimeMillis;
    private Word currentWord;

    public GamePanel(MainFrame mainFrame, GameEngine gameEngine) {
        super(new BorderLayout());
        this.mainFrame = mainFrame;
        this.gameEngine = gameEngine;
        // setBackground(RetroTheme.getBackground());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false); // Transparent
        // topPanel.setBackground(RetroTheme.getBackground());

        scoreLabel = new JLabel("SCORE: 0");
        scoreLabel.setFont(RetroTheme.getButtonFont());
        scoreLabel.setForeground(RetroTheme.getAccentTertiary());
        topPanel.add(scoreLabel, BorderLayout.WEST);

        timerLabel = new JLabel("TIME: --");
        timerLabel.setFont(RetroTheme.getButtonFont());
        timerLabel.setForeground(RetroTheme.getAccentPrimary());
        topPanel.add(timerLabel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false); // Transparent
        // centerPanel.setBackground(RetroTheme.getBackground());
        wordLabel = new JLabel("READY?");
        wordLabel.setFont(RetroTheme.getBigWordFont());
        wordLabel.setForeground(RetroTheme.getTextPrimary());
        centerPanel.add(wordLabel);
        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false); // Transparent
        // bottomPanel.setBackground(RetroTheme.getBackground());
        inputField = new JTextField(20);
        inputField.setFont(RetroTheme.getTitleFont().deriveFont(32f));
        inputField.setBackground(RetroTheme.getBackground());
        inputField.setForeground(RetroTheme.getAccentSecondary());
        inputField.setCaretColor(RetroTheme.getAccentPrimary());
        inputField.setBorder(BorderFactory.createLineBorder(RetroTheme.getAccentPrimary(), 2));
        inputField.setHorizontalAlignment(JTextField.CENTER);
        inputField.setEnabled(false);
        inputField.addActionListener(e -> processInput());
        bottomPanel.add(inputField);
        add(bottomPanel, BorderLayout.SOUTH);

        JButton quitButton = new JButton("QUIT");
        RetroTheme.applyButtonStyling(quitButton);
        quitButton.addActionListener(e -> endGame());
        topPanel.add(quitButton, BorderLayout.CENTER);

        setupKeyBindings();

        startRound();
    }

    private void setupKeyBindings() {
        InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        im.put(com.retrokey.util.KeyBindingManager.getInstance()
                .getKeyStroke(com.retrokey.util.KeyBindingManager.ACTION_QUIT), "quit");
        am.put("quit", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                endGame();
            }
        });

        im.put(com.retrokey.util.KeyBindingManager.getInstance()
                .getKeyStroke(com.retrokey.util.KeyBindingManager.ACTION_RESTART), "restart");
        am.put("restart", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Restart logic (simple reload of panel)
                mainFrame.showPanel("MENU");
            }
        });
    }

    private void startRound() {
        currentWord = gameEngine.getNextWord();
        if (currentWord == null) {
            JOptionPane.showMessageDialog(this, "No words found in database!", "Error", JOptionPane.ERROR_MESSAGE);
            endGame();
            return;
        }

        wordLabel.setText(currentWord.getText());
        wordLabel.setForeground(RetroTheme.getTextPrimary());
        inputField.setText("");
        inputField.setEnabled(false);
        inputField.requestFocus();

        // Show word for 2 seconds
        if (wordDisplayTimer != null && wordDisplayTimer.isRunning())
            wordDisplayTimer.stop();
        wordDisplayTimer = new Timer(2000, e -> {
            wordLabel.setText("TYPE REVERSED!");
            wordLabel.setForeground(RetroTheme.getAccentSecondary());
            inputField.setEnabled(true);
            inputField.requestFocus();
            startTimer();
        });
        wordDisplayTimer.setRepeats(false);
        wordDisplayTimer.start();
    }

    private void startTimer() {
        switch (gameEngine.getCurrentDifficulty()) {
            case EASY:
                maxTimeMillis = 10000;
                break;
            case MEDIUM:
                maxTimeMillis = 8000;
                break;
            case HARD:
                maxTimeMillis = 6000;
                break;
        }
        startTime = System.currentTimeMillis();

        if (gameTimer != null && gameTimer.isRunning())
            gameTimer.stop();
        gameTimer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long elapsed = System.currentTimeMillis() - startTime;
                long remaining = maxTimeMillis - elapsed;
                if (remaining <= 0) {
                    timerLabel.setText("TIME: 0.0s");
                    timerLabel.setForeground(Color.RED);
                    processInput(); // Auto-submit on timeout
                } else {
                    timerLabel.setText(String.format("TIME: %.1fs", remaining / 1000.0));
                    if (remaining < 3000)
                        timerLabel.setForeground(Color.RED);
                    else
                        timerLabel.setForeground(RetroTheme.getAccentPrimary());
                }
            }
        });
        gameTimer.start();
    }

    private void processInput() {
        if (gameTimer != null)
            gameTimer.stop();
        long timeTaken = System.currentTimeMillis() - startTime;
        String input = inputField.getText().trim();

        boolean correct = gameEngine.processInput(currentWord, input, timeTaken, maxTimeMillis);
        scoreLabel.setText("SCORE: " + gameEngine.getTotalScore());

        if (correct) {
            wordLabel.setText("CORRECT!");
            wordLabel.setForeground(Color.GREEN);
        } else {
            wordLabel.setText("WRONG!");
            wordLabel.setForeground(Color.RED);
        }

        // Delay before next round
        Timer delay = new Timer(1000, e -> {
            startRound();
        });
        delay.setRepeats(false);
        delay.start();
    }

    private void endGame() {
        if (gameTimer != null)
            gameTimer.stop();
        if (wordDisplayTimer != null)
            wordDisplayTimer.stop();
        gameEngine.endGame();
        ResultPanel resultPanel = new ResultPanel(mainFrame, gameEngine);
        mainFrame.addPanel(resultPanel, "RESULT");
        mainFrame.showPanel("RESULT");
    }
}
