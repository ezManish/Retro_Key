package com.retrokey.gui.theme;

import java.awt.Color;
import java.awt.Font;

public interface Theme {
    String getName();

    Color getBackground();

    Color getTextPrimary();

    Color getTextSecondary();

    Color getAccentPrimary(); // e.g. Neon Cyan

    Color getAccentSecondary(); // e.g. Neon Pink

    Color getAccentTertiary(); // e.g. Neon Purple

    Color getSuccess();

    Color getError();

    Font getTitleFont();

    Font getSubtitleFont();

    Font getBigWordFont();

    Font getButtonFont();

    Font getTextFont();
}
