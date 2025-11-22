package com.retrokey.gui;

import java.awt.*;

public class RetroTheme {
    // Cyberpunk / Synthwave Palette
    public static final Color BACKGROUND_DARK = new Color(10, 10, 20); // Very dark blue/black
    public static final Color NEON_PINK = new Color(255, 0, 128);
    public static final Color NEON_CYAN = new Color(0, 255, 255);
    public static final Color NEON_PURPLE = new Color(147, 0, 211);
    public static final Color TEXT_WHITE = new Color(240, 240, 255);

    // Fonts
    public static final Font TITLE_FONT = new Font("Monospaced", Font.BOLD | Font.ITALIC, 48);
    public static final Font SUBTITLE_FONT = new Font("Monospaced", Font.PLAIN, 20);
    public static final Font BUTTON_FONT = new Font("Monospaced", Font.BOLD, 18);
    public static final Font TEXT_FONT = new Font("Monospaced", Font.PLAIN, 16);
    public static final Font BIG_WORD_FONT = new Font("Monospaced", Font.BOLD, 60);

    public static void applyButtonStyling(javax.swing.JButton button) {
        button.setFont(BUTTON_FONT);
        button.setForeground(NEON_CYAN);
        button.setBackground(BACKGROUND_DARK);
        button.setBorder(javax.swing.BorderFactory.createLineBorder(NEON_PINK, 2));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(NEON_PINK);
                button.setForeground(BACKGROUND_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(BACKGROUND_DARK);
                button.setForeground(NEON_CYAN);
            }
        });
    }
}
