package com.retrokey.gui;

import com.retrokey.gui.theme.Theme;
import com.retrokey.gui.theme.ThemeManager;

import javax.swing.*;
import java.awt.*;

public class RetroTheme {

    // Proxy methods to get colors from current theme
    public static Color getBackground() {
        return ThemeManager.getInstance().getTheme().getBackground();
    }

    public static Color getTextPrimary() {
        return ThemeManager.getInstance().getTheme().getTextPrimary();
    }

    public static Color getTextSecondary() {
        return ThemeManager.getInstance().getTheme().getTextSecondary();
    }

    public static Color getAccentPrimary() {
        return ThemeManager.getInstance().getTheme().getAccentPrimary();
    }

    public static Color getAccentSecondary() {
        return ThemeManager.getInstance().getTheme().getAccentSecondary();
    }

    public static Color getAccentTertiary() {
        return ThemeManager.getInstance().getTheme().getAccentTertiary();
    }

    public static Color getSuccess() {
        return ThemeManager.getInstance().getTheme().getSuccess();
    }

    public static Color getError() {
        return ThemeManager.getInstance().getTheme().getError();
    }

    // Fonts
    public static Font getTitleFont() {
        return ThemeManager.getInstance().getTheme().getTitleFont();
    }

    public static Font getSubtitleFont() {
        return ThemeManager.getInstance().getTheme().getSubtitleFont();
    }

    public static Font getBigWordFont() {
        return ThemeManager.getInstance().getTheme().getBigWordFont();
    }

    public static Font getButtonFont() {
        return ThemeManager.getInstance().getTheme().getButtonFont();
    }

    public static Font getTextFont() {
        return ThemeManager.getInstance().getTheme().getTextFont();
    }

    // Helper for styling buttons
    public static void applyButtonStyling(JButton button) {
        Theme theme = ThemeManager.getInstance().getTheme();
        button.setFont(theme.getButtonFont());
        button.setBackground(theme.getBackground());
        button.setForeground(theme.getAccentPrimary());
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(theme.getAccentPrimary(), 2));

        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(theme.getAccentPrimary());
                button.setForeground(theme.getBackground());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(theme.getBackground());
                button.setForeground(theme.getAccentPrimary());
            }
        });
    }
}
