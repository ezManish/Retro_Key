package com.retrokey.gui.theme;

import java.awt.Color;

public class MatrixTheme extends BaseTheme {
    @Override
    public String getName() {
        return "Matrix";
    }

    @Override
    public Color getBackground() {
        return Color.BLACK;
    }

    @Override
    public Color getTextPrimary() {
        return new Color(0, 255, 0);
    } // Lime

    @Override
    public Color getTextSecondary() {
        return new Color(0, 128, 0);
    } // Dark Green

    @Override
    public Color getAccentPrimary() {
        return new Color(50, 205, 50);
    } // Lime Green

    @Override
    public Color getAccentSecondary() {
        return new Color(34, 139, 34);
    } // Forest Green

    @Override
    public Color getAccentTertiary() {
        return new Color(144, 238, 144);
    } // Light Green

    @Override
    public Color getSuccess() {
        return new Color(0, 255, 0);
    }

    @Override
    public Color getError() {
        return new Color(255, 0, 0);
    }
}
