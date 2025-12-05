package com.retrokey.gui;

import com.retrokey.gui.theme.ThemeManager;
import com.retrokey.util.KeyBindingManager;

import javax.swing.*;
import java.awt.*;

public class SettingsPanel extends JPanel {
    private MainFrame mainFrame;
    private JComboBox<String> themeSelector;

    public SettingsPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());

        initUI();
    }

    private void initUI() {
        removeAll();
        setBackground(RetroTheme.getBackground());

        // Header
        JLabel titleLabel = new JLabel("SETTINGS", SwingConstants.CENTER);
        titleLabel.setFont(RetroTheme.getTitleFont());
        titleLabel.setForeground(RetroTheme.getAccentPrimary());
        add(titleLabel, BorderLayout.NORTH);

        // Center Content
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(RetroTheme.getBackground());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Theme Selection
        JLabel themeLabel = new JLabel("Theme:");
        themeLabel.setFont(RetroTheme.getButtonFont());
        themeLabel.setForeground(RetroTheme.getTextPrimary());

        themeSelector = new JComboBox<>(ThemeManager.getInstance().getAvailableThemes());
        themeSelector.setSelectedItem(ThemeManager.getInstance().getTheme().getName());
        themeSelector.setFont(RetroTheme.getButtonFont());
        themeSelector.addActionListener(e -> {
            String selected = (String) themeSelector.getSelectedItem();
            ThemeManager.getInstance().setThemeByName(selected);
        });

        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(themeLabel, gbc);
        gbc.gridx = 1;
        centerPanel.add(themeSelector, gbc);

        // Key Bindings Section
        JLabel keysLabel = new JLabel("Key Bindings:");
        keysLabel.setFont(RetroTheme.getButtonFont());
        keysLabel.setForeground(RetroTheme.getTextPrimary());
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 10, 10);
        centerPanel.add(keysLabel, gbc);

        JPanel keysPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        keysPanel.setBackground(RetroTheme.getBackground());

        addKeyBindingRow(keysPanel, "Quit Game", KeyBindingManager.ACTION_QUIT);
        addKeyBindingRow(keysPanel, "Restart", KeyBindingManager.ACTION_RESTART);

        gbc.gridy = 2;
        centerPanel.add(keysPanel, gbc);

        add(centerPanel, BorderLayout.CENTER);

        // Back Button
        JButton backButton = new JButton("BACK");
        RetroTheme.applyButtonStyling(backButton);
        backButton.addActionListener(e -> mainFrame.showPanel("MENU"));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(RetroTheme.getBackground());
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addKeyBindingRow(JPanel panel, String label, String actionKey) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(RetroTheme.getTextFont());
        lbl.setForeground(RetroTheme.getTextSecondary());

        JButton btn = new JButton(KeyBindingManager.getInstance().getKeyStroke(actionKey).toString()
                .replace("pressed ", ""));
        RetroTheme.applyButtonStyling(btn);
        btn.setFont(RetroTheme.getTextFont());

        btn.addActionListener(e -> {
            btn.setText("Press any key...");
            btn.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyPressed(java.awt.event.KeyEvent evt) {
                    KeyStroke ks = KeyStroke.getKeyStroke(evt.getKeyCode(), evt.getModifiersEx());
                    KeyBindingManager.getInstance().setBinding(actionKey, ks);
                    btn.setText(ks.toString().replace("pressed ", ""));
                    btn.removeKeyListener(this);
                }
            });
            btn.requestFocus();
        });

        panel.add(lbl);
        panel.add(btn);
    }

    public void refreshUI() {
        initUI();
        revalidate();
        repaint();
    }
}
