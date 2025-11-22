package com.retrokey.gui;

import javax.swing.*;
import java.awt.*;

public class RetroBackgroundPanel extends JPanel {

    public RetroBackgroundPanel() {
        super();
        setOpaque(true);
    }

    public RetroBackgroundPanel(LayoutManager layout) {
        super(layout);
        setOpaque(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // 1. Background Gradient (Deep Space to Horizon)
        GradientPaint bgGradient = new GradientPaint(
                0, 0, new Color(5, 5, 15), // Deep space black/blue
                0, height, new Color(25, 0, 40) // Horizon purple/dark
        );
        g2d.setPaint(bgGradient);
        g2d.fillRect(0, 0, width, height);

        // 2. Retro Grid (Perspective)
        g2d.setColor(new Color(255, 0, 128, 60)); // Neon Pink with low opacity

        // Horizon line (approx 60% down)
        int horizonY = (int) (height * 0.6);

        // Vertical perspective lines
        int centerX = width / 2;
        for (int i = -10; i <= 10; i++) {
            // Lines fanning out from center horizon
            int x1 = centerX + (i * 40); // Top (at horizon)
            int x2 = centerX + (i * 200); // Bottom (spread out)
            g2d.drawLine(x1, horizonY, x2, height);
        }

        // Horizontal grid lines (getting closer together as they go up)
        for (int i = 0; i < 10; i++) {
            int y = height - (i * i * 4); // Quadratic spacing for perspective feel
            if (y < horizonY)
                break;
            g2d.drawLine(0, y, width, y);
        }

        // Horizon Glow Line
        g2d.setColor(new Color(0, 255, 255, 100)); // Cyan glow
        g2d.drawLine(0, horizonY, width, horizonY);
    }
}
