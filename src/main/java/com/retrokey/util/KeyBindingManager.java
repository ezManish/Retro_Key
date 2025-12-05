package com.retrokey.util;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.prefs.Preferences;

public class KeyBindingManager {
    private static KeyBindingManager instance;
    private Preferences prefs;
    private Map<String, KeyStroke> bindings;

    public static final String ACTION_QUIT = "QUIT_GAME";
    public static final String ACTION_RESTART = "RESTART_GAME";

    private KeyBindingManager() {
        prefs = Preferences.userNodeForPackage(KeyBindingManager.class);
        bindings = new HashMap<>();
        loadBindings();
    }

    public static synchronized KeyBindingManager getInstance() {
        if (instance == null) {
            instance = new KeyBindingManager();
        }
        return instance;
    }

    private void loadBindings() {
        // Default bindings
        bindings.put(ACTION_QUIT, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0));
        bindings.put(ACTION_RESTART, KeyStroke.getKeyStroke(KeyEvent.VK_R, KeyEvent.CTRL_DOWN_MASK));

        // Load from prefs
        String quitKey = prefs.get(ACTION_QUIT, "ESCAPE");
        String restartKey = prefs.get(ACTION_RESTART, "ctrl R");

        try {
            bindings.put(ACTION_QUIT, KeyStroke.getKeyStroke(quitKey));
            bindings.put(ACTION_RESTART, KeyStroke.getKeyStroke(restartKey));
        } catch (Exception e) {
            System.err.println("Failed to parse key bindings, using defaults");
        }
    }

    public KeyStroke getKeyStroke(String action) {
        return bindings.get(action);
    }

    public void setBinding(String action, KeyStroke keyStroke) {
        bindings.put(action, keyStroke);
        // Save to prefs (simplified format)
        prefs.put(action, keyStroke.toString().replace("pressed ", ""));
    }

    public Map<String, KeyStroke> getBindings() {
        return new HashMap<>(bindings);
    }
}
