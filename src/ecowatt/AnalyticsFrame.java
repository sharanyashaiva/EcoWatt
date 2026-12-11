
package ecowatt;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AnalyticsFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private final double energy;
    private final double waste;

    public AnalyticsFrame(String classroom,
                          double energy,
                          double waste) {

        this.energy = energy;
        this.waste = Math.min(Math.max(waste, 0), energy);

        setTitle("EcoWatt - Energy Analytics");
        setSize(900, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(new Color(246, 246, 242));
        main.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel heading = new JLabel("Energy Analytics");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(new Color(45, 45, 45));

        JLabel subheading = new JLabel(
                "Classroom: " + classroom
                + " | Daily energy analysis");

        subheading.setFont(new Font("Arial", Font.PLAIN, 14));
        subheading.setForeground(new Color(110, 110, 110));

        JPanel headingPanel = new JPanel();
        headingPanel.setBackground(new Color(246, 246, 242));
        headingPanel.setLayout(new BoxLayout(
                headingPanel, BoxLayout.Y_AXIS));

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(7));
        headingPanel.add(subheading);

        JPanel charts = new JPanel(new GridLayout(1, 2, 20, 0));
        charts.setBackground(new Color(246, 246, 242));

        charts.add(new BarChartPanel());
        charts.add(new DonutChartPanel());

        JLabel footer = new JLabel(
                "All values are estimates based on entered appliance data.");

        footer.setFont(new Font("Arial", Font.ITALIC, 12));
        footer.setForeground(new Color(120, 120, 120));

        main.add(headingPanel, BorderLayout.NORTH);
        main.add(charts, BorderLayout.CENTER);
        main.add(footer, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    // BAR CHART
    class BarChartPanel extends JPanel {

        private static final long serialVersionUID = 1L;

        BarChartPanel() {
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(225, 225, 220)),
                    new EmptyBorder(15, 15, 15, 15)
            ));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();

            g2.setColor(new Color(55, 55, 55));
            g2.setFont(new Font("Arial", Font.BOLD, 17));
            g2.drawString("Energy Comparison", 15, 30);

            int chartBottom = height - 85;
            int chartTop = 100;
            int chartHeight = chartBottom - chartTop;

            double normal = Math.max(0, energy - waste);
            double maximum = Math.max(energy, 1);

            int normalHeight =
                    (int) (normal / maximum * chartHeight);

            int wasteHeight =
                    (int) (waste / maximum * chartHeight);

            int barWidth = Math.min(85, width / 4);

            int firstX = width / 4 - barWidth / 2;
            int secondX = (3 * width) / 4 - barWidth / 2;

            g2.setColor(new Color(225, 225, 220));
            g2.drawLine(35, chartBottom,
                    width - 25, chartBottom);

            g2.setColor(new Color(112, 139, 119));
            g2.fillRoundRect(firstX,
                    chartBottom - normalHeight,
                    barWidth, normalHeight, 10, 10);

            g2.setColor(new Color(220, 170, 75));
            g2.fillRoundRect(secondX,
                    chartBottom - wasteHeight,
                    barWidth, wasteHeight, 10, 10);

            g2.setFont(new Font("Arial", Font.BOLD, 13));
            g2.setColor(new Color(55, 55, 55));

            g2.drawString(
                    String.format("%.2f", normal),
                    firstX, chartBottom - normalHeight - 10);

            g2.drawString(
                    String.format("%.2f", waste),
                    secondX, chartBottom - wasteHeight - 10);

            g2.setFont(new Font("Arial", Font.PLAIN, 12));

            g2.drawString("Normal usage",
                    firstX - 10, chartBottom + 22);

            g2.drawString("Possible waste",
                    secondX - 10, chartBottom + 22);

            g2.drawString("Energy in kWh",
                    15, height - 20);

            g2.dispose();
        }
    }

    // DOUGHNUT CHART
    class DonutChartPanel extends JPanel {

        private static final long serialVersionUID = 1L;

        DonutChartPanel() {
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(225, 225, 220)),
                    new EmptyBorder(15, 15, 15, 15)
            ));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();

            g2.setColor(new Color(55, 55, 55));
            g2.setFont(new Font("Arial", Font.BOLD, 17));
            g2.drawString("Energy Breakdown", 15, 30);

            int size = Math.min(width - 65, height - 155);
            size = Math.max(100, size);

            int x = (width - size) / 2;
            int y = 65;

            double normal = Math.max(0, energy - waste);

            int wasteAngle = energy > 0
                    ? (int) Math.round(waste / energy * 360)
                    : 0;

            int normalAngle = 360 - wasteAngle;

            g2.setColor(new Color(112, 139, 119));
            g2.fillArc(x, y, size, size,
                    90, normalAngle);

            g2.setColor(new Color(220, 170, 75));
            g2.fillArc(x, y, size, size,
                    90 - normalAngle, wasteAngle);

            // Create doughnut hole
            int hole = size / 2;

            g2.setColor(Color.WHITE);
            g2.fillOval(
                    x + (size - hole) / 2,
                    y + (size - hole) / 2,
                    hole, hole);

            g2.setColor(new Color(55, 55, 55));
            g2.setFont(new Font("Arial", Font.BOLD, 17));

            String total = String.format("%.2f", energy);
            FontMetrics fm = g2.getFontMetrics();

            g2.drawString(total,
                    width / 2 - fm.stringWidth(total) / 2,
                    y + size / 2 + 5);

            int legendY = y + size + 25;

            g2.setColor(new Color(112, 139, 119));
            g2.fillRect(25, legendY, 13, 13);

            g2.setColor(new Color(55, 55, 55));
            g2.setFont(new Font("Arial", Font.PLAIN, 12));
            g2.drawString(
                    String.format("Normal: %.2f kWh", normal),
                    45, legendY + 12);

            g2.setColor(new Color(220, 170, 75));
            g2.fillRect(25, legendY + 23, 13, 13);

            g2.setColor(new Color(55, 55, 55));
            g2.drawString(
                    String.format("Possible waste: %.2f kWh", waste),
                    45, legendY + 35);

            g2.dispose();
        }
    }
}
