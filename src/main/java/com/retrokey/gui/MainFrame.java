package com.retrokey.gui;

import com.formdev.flatlaf.FlatDarkLaf;
import com.retrokey.gui.theme.Theme;
import com.retrokey.gui.theme.ThemeManager;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame implements ThemeManager.ThemeChangeListener {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private MenuPanel menuPanel;
    private SettingsPanel settingsPanel;

    public MainFrame() {
        setTitle("RetroKey - Mirror Typing Challenge");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // Initialize Theme Manager
        ThemeManager.getInstance().addListener(this);
        applyTheme(ThemeManager.getInstance().getTheme());

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(RetroTheme.getBackground());

        menuPanel = new MenuPanel(this);
        settingsPanel = new SettingsPanel(this);

        addPanel(menuPanel, "MENU");
        addPanel(settingsPanel, "SETTINGS");

        add(mainPanel);
    }

    private void applyTheme(Theme theme) {
        try {
            // Update UIManager defaults if needed, though we mostly use RetroTheme getters
            UIManager.put("Panel.background", theme.getBackground());
            UIManager.put("Label.foreground", theme.getTextPrimary());
            UIManager.put("TextField.background", theme.getBackground());
            UIManager.put("TextField.foreground", theme.getAccentPrimary());
            UIManager.put("TextField.caretForeground", theme.getAccentSecondary());

            if (mainPanel != null) {
                mainPanel.setBackground(theme.getBackground());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        applyTheme(newTheme);
        if (menuPanel != null)
            menuPanel.refreshTheme();
        if (settingsPanel != null)
            settingsPanel.refreshUI();
        SwingUtilities.updateComponentTreeUI(this);
    }

    public void showPanel(String name) {
        cardLayout.show(mainPanel, name);
    }

    public void addPanel(JPanel panel, String name) {
        mainPanel.add(panel, name);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.showPanel("MENU");
            frame.setVisible(true);
        });
    }
}
