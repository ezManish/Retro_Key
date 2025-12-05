package com.retrokey.gui;

import com.retrokey.dao.PlayerDAO;
import com.retrokey.model.Player;
import com.retrokey.service.GameEngine;

import com.retrokey.model.Word;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends RetroBackgroundPanel {
    private MainFrame mainFrame;
    private JTextField usernameField;
    private JComboBox<String> difficultyCombo;

    // UI Components to refresh
    private JLabel titleLabel;
    private JLabel subtitleLabel;
    private JLabel userLabel;
    private JLabel diffLabel;
    private JButton startButton;
    private JButton settingsButton;
    private JButton exitButton;

    public MenuPanel(MainFrame mainFrame) {
        super(new GridBagLayout());
        this.mainFrame = mainFrame;

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        titleLabel = new JLabel("RETRO KEY", SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        subtitleLabel = new JLabel("MIRROR TYPING CHALLENGE", SwingConstants.CENTER);
        gbc.gridy = 1;
        add(subtitleLabel, gbc);

        userLabel = new JLabel("ENTER USERNAME:");
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        add(userLabel, gbc);

        usernameField = new JTextField(15);
        gbc.gridx = 1;
        add(usernameField, gbc);

        diffLabel = new JLabel("DIFFICULTY:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(diffLabel, gbc);

        String[] difficulties = { "DYNAMIC (AUTO)", "EASY", "MEDIUM", "HARD" };
        difficultyCombo = new JComboBox<>(difficulties);
        gbc.gridx = 1;
        add(difficultyCombo, gbc);

        startButton = new JButton("START GAME");
        startButton.addActionListener(e -> startGame());
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        add(startButton, gbc);

        settingsButton = new JButton("SETTINGS");
        settingsButton.addActionListener(e -> mainFrame.showPanel("SETTINGS"));
        gbc.gridy = 5;
        add(settingsButton, gbc);

        exitButton = new JButton("EXIT");
        exitButton.addActionListener(e -> System.exit(0));
        gbc.gridy = 6;
        add(exitButton, gbc);

        refreshTheme();
    }

    public void refreshTheme() {
        titleLabel.setFont(RetroTheme.getTitleFont());
        titleLabel.setForeground(RetroTheme.getAccentSecondary()); // Pink

        subtitleLabel.setFont(RetroTheme.getButtonFont()); // Use button font for subtitle
        subtitleLabel.setForeground(RetroTheme.getAccentPrimary()); // Cyan

        userLabel.setFont(RetroTheme.getButtonFont());
        userLabel.setForeground(RetroTheme.getTextPrimary());

        usernameField.setFont(RetroTheme.getButtonFont());
        usernameField.setBorder(BorderFactory.createLineBorder(RetroTheme.getAccentTertiary(), 1));
        usernameField.setBackground(RetroTheme.getBackground());
        usernameField.setForeground(RetroTheme.getAccentPrimary());

        diffLabel.setFont(RetroTheme.getButtonFont());
        diffLabel.setForeground(RetroTheme.getTextPrimary());

        difficultyCombo.setFont(RetroTheme.getButtonFont());
        difficultyCombo.setBackground(RetroTheme.getBackground());
        difficultyCombo.setForeground(RetroTheme.getAccentPrimary());

        RetroTheme.applyButtonStyling(startButton);
        RetroTheme.applyButtonStyling(settingsButton);
        RetroTheme.applyButtonStyling(exitButton);

        repaint();
    }

    private void startGame() {
        String username = usernameField.getText().trim();
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a username!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        PlayerDAO playerDAO = new PlayerDAO();
        Player player = playerDAO.getOrCreatePlayer(username);
        GameEngine gameEngine = new GameEngine(player);

        String selectedDiff = (String) difficultyCombo.getSelectedItem();
        if (selectedDiff != null && !selectedDiff.startsWith("DYNAMIC")) {
            Word.Difficulty diff = Word.Difficulty.valueOf(selectedDiff);
            gameEngine.setFixedDifficulty(diff);
        }

        GamePanel gamePanel = new GamePanel(mainFrame, gameEngine);
        mainFrame.addPanel(gamePanel, "GAME");
        mainFrame.showPanel("GAME");
    }
}
