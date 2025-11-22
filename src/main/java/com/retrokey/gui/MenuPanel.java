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

    public MenuPanel(MainFrame mainFrame) {
        super(new GridBagLayout());
        this.mainFrame = mainFrame;
        // setBackground(RetroTheme.BACKGROUND_DARK); // Removed to show retro grid

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("RETRO KEY", SwingConstants.CENTER);
        titleLabel.setFont(RetroTheme.TITLE_FONT);
        titleLabel.setForeground(RetroTheme.NEON_PINK);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        JLabel subtitleLabel = new JLabel("MIRROR TYPING CHALLENGE", SwingConstants.CENTER);
        subtitleLabel.setFont(RetroTheme.SUBTITLE_FONT);
        subtitleLabel.setForeground(RetroTheme.NEON_CYAN);
        gbc.gridy = 1;
        add(subtitleLabel, gbc);

        JLabel userLabel = new JLabel("ENTER USERNAME:");
        userLabel.setFont(RetroTheme.TEXT_FONT);
        userLabel.setForeground(RetroTheme.TEXT_WHITE);
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        add(userLabel, gbc);

        usernameField = new JTextField(15);
        usernameField.setFont(RetroTheme.TEXT_FONT);
        usernameField.setBorder(BorderFactory.createLineBorder(RetroTheme.NEON_PURPLE, 1));
        gbc.gridx = 1;
        add(usernameField, gbc);

        JLabel diffLabel = new JLabel("DIFFICULTY:");
        diffLabel.setFont(RetroTheme.TEXT_FONT);
        diffLabel.setForeground(RetroTheme.TEXT_WHITE);
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(diffLabel, gbc);

        String[] difficulties = { "DYNAMIC (AUTO)", "EASY", "MEDIUM", "HARD" };
        difficultyCombo = new JComboBox<>(difficulties);
        difficultyCombo.setFont(RetroTheme.TEXT_FONT);
        difficultyCombo.setBackground(RetroTheme.BACKGROUND_DARK);
        difficultyCombo.setForeground(RetroTheme.NEON_CYAN);
        // Custom renderer for combobox to match theme better could be added here
        gbc.gridx = 1;
        add(difficultyCombo, gbc);

        JButton startButton = new JButton("START GAME");
        RetroTheme.applyButtonStyling(startButton);
        startButton.addActionListener(e -> startGame());
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        add(startButton, gbc);

        JButton exitButton = new JButton("EXIT");
        RetroTheme.applyButtonStyling(exitButton);
        exitButton.addActionListener(e -> System.exit(0));
        gbc.gridy = 5;
        add(exitButton, gbc);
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
