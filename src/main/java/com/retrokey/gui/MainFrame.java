package com.retrokey.gui;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public MainFrame() {
        setTitle("RetroKey - Mirror Typing Challenge");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
            // Override defaults with our theme
            UIManager.put("Panel.background", RetroTheme.BACKGROUND_DARK);
            UIManager.put("Label.foreground", RetroTheme.TEXT_WHITE);
            UIManager.put("TextField.background", RetroTheme.BACKGROUND_DARK);
            UIManager.put("TextField.foreground", RetroTheme.NEON_CYAN);
            UIManager.put("TextField.caretForeground", RetroTheme.NEON_PINK);
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF");
        }

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(RetroTheme.BACKGROUND_DARK);

        add(mainPanel);
    }

    public void showPanel(String name) {
        cardLayout.show(mainPanel, name);
    }

    public void addPanel(JPanel panel, String name) {
        mainPanel.add(panel, name);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.addPanel(new MenuPanel(frame), "MENU");
            frame.showPanel("MENU");
            frame.setVisible(true);
        });
    }
}
