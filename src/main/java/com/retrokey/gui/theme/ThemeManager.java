package com.retrokey.gui.theme;

import java.util.ArrayList;
import java.util.List;
import java.util.prefs.Preferences;

public class ThemeManager {
    private static ThemeManager instance;
    private Theme currentTheme;
    private List<ThemeChangeListener> listeners;
    private Preferences prefs;

    public interface ThemeChangeListener {
        void onThemeChanged(Theme newTheme);
    }

    private ThemeManager() {
        listeners = new ArrayList<>();
        prefs = Preferences.userNodeForPackage(ThemeManager.class);

        // Load saved theme or default
        String savedTheme = prefs.get("theme", "Cyberpunk");
        setThemeByName(savedTheme);
    }

    public static synchronized ThemeManager getInstance() {
        if (instance == null) {
            instance = new ThemeManager();
        }
        return instance;
    }

    public Theme getTheme() {
        return currentTheme;
    }

    public void setTheme(Theme theme) {
        this.currentTheme = theme;
        prefs.put("theme", theme.getName());
        notifyListeners();
    }

    public void setThemeByName(String name) {
        switch (name) {
            case "Vaporwave":
                setTheme(new VaporwaveTheme());
                break;
            case "Matrix":
                setTheme(new MatrixTheme());
                break;
            case "Cyberpunk":
            default:
                setTheme(new CyberpunkTheme());
                break;
        }
    }

    public void addListener(ThemeChangeListener listener) {
        listeners.add(listener);
    }

    private void notifyListeners() {
        for (ThemeChangeListener listener : listeners) {
            listener.onThemeChanged(currentTheme);
        }
    }

    public String[] getAvailableThemes() {
        return new String[] { "Cyberpunk", "Vaporwave", "Matrix" };
    }
}
