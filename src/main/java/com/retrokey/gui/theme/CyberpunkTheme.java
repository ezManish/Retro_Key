package com.retrokey.gui.theme;

import java.awt.Color;

public class CyberpunkTheme extends BaseTheme {
    @Override
    public String getName() {
        return "Cyberpunk";
    }

    @Override
    public Color getBackground() {
        return new Color(10, 10, 20);
    }

    @Override
    public Color getTextPrimary() {
        return Color.WHITE;
    }

    @Override
    public Color getTextSecondary() {
        return new Color(200, 200, 200);
    }

    @Override
    public Color getAccentPrimary() {
        return new Color(0, 255, 255);
    } // Cyan

    @Override
    public Color getAccentSecondary() {
        return new Color(255, 0, 255);
    } // Pink

    @Override
    public Color getAccentTertiary() {
        return new Color(128, 0, 128);
    } // Purple

    @Override
    public Color getSuccess() {
        return Color.GREEN;
    }

    @Override
    public Color getError() {
        return Color.RED;
    }
}
