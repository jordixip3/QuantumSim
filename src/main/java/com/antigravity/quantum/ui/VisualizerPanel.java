package com.antigravity.quantum.ui;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class VisualizerPanel extends JPanel {
    private double[] probabilities;
    private String[] labels;

    public VisualizerPanel(int numQubits) {
        int size = 1 << numQubits;
        probabilities = new double[size];
        labels = new String[size];

        // Generate Labels |00...0>
        for (int i = 0; i < size; i++) {
            StringBuilder sb = new StringBuilder("|");
            String bin = Integer.toBinaryString(i);
            while (bin.length() < numQubits)
                bin = "0" + bin;
            sb.append(bin).append(">");
            labels[i] = sb.toString();
        }

        // Default to state 0
        probabilities[0] = 1.0;

        setPreferredSize(new Dimension(300, 400));
        setBackground(new Color(40, 40, 40));
    }

    public void updateState(double[] newProbs) {
        this.probabilities = newProbs;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        int barHeight = h / probabilities.length;

        DecimalFormat df = new DecimalFormat("0.0%");

        for (int i = 0; i < probabilities.length; i++) {
            int y = i * barHeight;
            int barW = (int) (probabilities[i] * (w - 100)); // Leave room for text

            // Bar Background
            g2.setColor(new Color(60, 60, 60));
            g2.fillRect(50, y + 5, w - 60, barHeight - 10);

            // Value Bar (Gradient)
            if (barW > 0) {
                GradientPaint gp = new GradientPaint(50, y, new Color(0, 120, 215), 50 + barW, y,
                        new Color(0, 200, 255));
                g2.setPaint(gp);
                g2.fillRect(50, y + 5, barW, barHeight - 10);
            }

            // Text
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Consolas", Font.BOLD, 14));
            g2.drawString(labels[i], 5, y + barHeight / 2 + 5);
            g2.drawString(df.format(probabilities[i]), 55 + barW, y + barHeight / 2 + 5);
        }
    }
}
