package com.retrokey.gui.theme;

import java.awt.Color;

public class VaporwaveTheme extends BaseTheme {
    @Override
    public String getName() {
        return "Vaporwave";
    }

    @Override
    public Color getBackground() {
        return new Color(255, 240, 245);
    } // Lavender Blush

    @Override
    public Color getTextPrimary() {
        return new Color(75, 0, 130);
    } // Indigo

    @Override
    public Color getTextSecondary() {
        return new Color(138, 43, 226);
    } // Blue Violet

    @Override
    public Color getAccentPrimary() {
        return new Color(0, 206, 209);
    } // Dark Turquoise

    @Override
    public Color getAccentSecondary() {
        return new Color(255, 105, 180);
    } // Hot Pink

    @Override
    public Color getAccentTertiary() {
        return new Color(147, 112, 219);
    } // Medium Purple

    @Override
    public Color getSuccess() {
        return new Color(50, 205, 50);
    } // Lime Green

    @Override
    public Color getError() {
        return new Color(255, 69, 0);
    } // Red Orange
}
