package com.retrokey.gui.theme;

import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.File;

public abstract class BaseTheme implements Theme {

    protected Font loadFont(String path, float size) {
        try {
            // In a real app, load from resources. For now, we'll use a fallback or system
            // font.
            // Since the original code used "Monospaced", we will stick to that or "Courier
            // New"
            return new Font("Monospaced", Font.BOLD, (int) size);
        } catch (Exception e) {
            return new Font("Serif", Font.PLAIN, (int) size);
        }
    }

    @Override
    public Font getTitleFont() {
        return new Font("Monospaced", Font.BOLD, 48);
    }

    @Override
    public Font getSubtitleFont() {
        return new Font("Monospaced", Font.BOLD, 24);
    }

    @Override
    public Font getBigWordFont() {
        return new Font("Monospaced", Font.BOLD, 64);
    }

    @Override
    public Font getButtonFont() {
        return new Font("Monospaced", Font.BOLD, 24);
    }

    @Override
    public Font getTextFont() {
        return new Font("Monospaced", Font.PLAIN, 18);
    }
}
