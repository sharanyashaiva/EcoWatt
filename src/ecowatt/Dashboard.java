
package ecowatt;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.net.URL;

public class Dashboard extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField classroomField;
    private JTextField lightsField;
    private JTextField fansField;
    private JTextField onHoursField;
    private JTextField occupiedHoursField;

    private JLabel energyValue;
    private JLabel wasteValue;
    private JLabel dailyBillValue;
    private JLabel monthlyBillValue;
    private JLabel savingsValue;
    private JLabel statusLabel;

    private JPanel statusPanel;

    private JButton reportButton;

    private double lastEnergy = 0;
    private double lastWaste = 0;
    private String lastClassroom = "No analysis yet";

    private int lastLights;
    private int lastFans;
    private double lastOnHours;
    private double lastOccupiedHours;
    private double lastDailyBill;
    private double lastMonthlyBill;
    private double lastSavings;

    public Dashboard() {

        setTitle("EcoWatt - Smart Electricity Waste Detection");
        setSize(1050, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(new Color(246, 246, 242));
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(15, 25, 15, 25));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        left.setBackground(Color.WHITE);

        JLabel logoLabel = new JLabel();
        logoLabel.setPreferredSize(new Dimension(80, 80));

        URL logoURL = getClass().getResource("/ecowatt/vvce_logo.jpg");

        if (logoURL == null) {
            logoURL = getClass().getResource("vvce_logo.jpg");
        }

        if (logoURL != null) {
            ImageIcon icon = new ImageIcon(logoURL);
            Image image = icon.getImage().getScaledInstance(
                    80, 80, Image.SCALE_SMOOTH);
            logoLabel.setIcon(new ImageIcon(image));
        } else {
            ImageIcon icon = new ImageIcon(
                    "D:/EcoWatt/src/ecowatt/vvce_logo.jpg");

            if (icon.getIconWidth() > 0) {
                Image image = icon.getImage().getScaledInstance(
                        80, 80, Image.SCALE_SMOOTH);
                logoLabel.setIcon(new ImageIcon(image));
            } else {
                logoLabel.setText("VVCE");
            }
        }

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(Color.WHITE);

        JLabel title = new JLabel("EcoWatt");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(new Color(45, 45, 45));

        JLabel subtitle = new JLabel(
                "Smart Electricity Waste Detection System");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(110, 110, 110));

        JLabel college = new JLabel(
                "Vidyavardhaka College of Engineering, Mysuru");
        college.setFont(new Font("Arial", Font.PLAIN, 12));
        college.setForeground(new Color(130, 130, 130));

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(4));
        titlePanel.add(subtitle);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(college);

        left.add(logoLabel);
        left.add(titlePanel);

        JLabel tag = new JLabel("SOFTWARE SIMULATION");
        tag.setFont(new Font("Arial", Font.BOLD, 11));
        tag.setForeground(new Color(150, 115, 35));

        header.add(left, BorderLayout.WEST);
        header.add(tag, BorderLayout.EAST);

        return header;
    }

    private JPanel createMainPanel() {

        JPanel main = new JPanel(new GridLayout(1, 2, 20, 0));
        main.setBackground(new Color(246, 246, 242));
        main.setBorder(new EmptyBorder(20, 25, 20, 25));

        main.add(createInputPanel());
        main.add(createResultPanel());

        return main;
    }

    private JPanel createInputPanel() {

        JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
        panel.setBackground(Color.WHITE);

        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(225, 225, 220)),
                new EmptyBorder(22, 22, 22, 22)
        ));

        JLabel heading = new JLabel("Classroom Details");
        heading.setFont(new Font("Arial", Font.BOLD, 21));

        classroomField = new JTextField();
        lightsField = new JTextField();
        fansField = new JTextField();
        onHoursField = new JTextField();
        occupiedHoursField = new JTextField();

        panel.add(heading);
        panel.add(createField("Classroom Name", classroomField));
        panel.add(createField("Number of Lights (20 W each)", lightsField));
        panel.add(createField("Number of Fans (60 W each)", fansField));
        panel.add(createField("Appliance ON Hours (0-24)", onHoursField));
        panel.add(createField("Classroom Occupied Hours (0-24)",
                occupiedHoursField));

        JButton detectButton = new JButton("DETECT ELECTRICITY WASTE");
        detectButton.setFont(new Font("Arial", Font.BOLD, 14));
        detectButton.setBackground(new Color(225, 177, 70));
        detectButton.setForeground(Color.BLACK);
        detectButton.setFocusPainted(false);
        detectButton.setBorder(new EmptyBorder(12, 10, 12, 10));
        detectButton.addActionListener(e -> detectElectricityWaste());

        panel.add(detectButton);

        return panel;
    }

    private JPanel createField(String labelText, JTextField field) {

        JPanel wrapper = new JPanel(new BorderLayout(0, 5));
        wrapper.setBackground(Color.WHITE);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 13));
        label.setForeground(new Color(75, 75, 75));

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(new CompoundBorder(
                new LineBorder(new Color(210, 210, 205)),
                new EmptyBorder(8, 8, 8, 8)
        ));

        wrapper.add(label, BorderLayout.NORTH);
        wrapper.add(field, BorderLayout.CENTER);

        return wrapper;
    }

    private JPanel createResultPanel() {

        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.setBackground(Color.WHITE);

        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(225, 225, 220)),
                new EmptyBorder(15, 18, 15, 18)
        ));

        JLabel heading = new JLabel("Energy & Cost Analysis");
        heading.setFont(new Font("Arial", Font.BOLD, 21));

        energyValue = new JLabel("0.00 kWh");
        wasteValue = new JLabel("0.00 kWh");
        dailyBillValue = new JLabel("₹0.00");
        monthlyBillValue = new JLabel("₹0.00");
        savingsValue = new JLabel("₹0.00");

        panel.add(heading);

        panel.add(createResultCard(
                "Estimated Daily Energy Consumption", energyValue));

        panel.add(createResultCard(
                "Estimated Possible Daily Wastage", wasteValue));

        panel.add(createResultCard(
                "Estimated Daily Electricity Bill", dailyBillValue));

        panel.add(createResultCard(
                "Estimated Monthly Electricity Bill", monthlyBillValue));

        panel.add(createResultCard(
                "Potential Monthly Savings", savingsValue));

        statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(new Color(240, 240, 235));
        statusPanel.setBorder(new EmptyBorder(9, 12, 9, 12));

        statusLabel = new JLabel(
                "<html><b>Waiting for input</b><br>" +
                "Enter classroom details to begin analysis.</html>");

        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusPanel.add(statusLabel, BorderLayout.CENTER);

        panel.add(statusPanel);

        // Four dashboard buttons

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        buttonPanel.setBackground(Color.WHITE);

        JButton analyticsButton = createActionButton(
                "VIEW ANALYTICS", new Color(65, 75, 68), Color.WHITE);

        analyticsButton.addActionListener(e -> {
            new AnalyticsFrame(lastClassroom, lastEnergy, lastWaste);
        });

        JButton historyButton = createActionButton(
                "VIEW HISTORY", new Color(65, 75, 68), Color.WHITE);

        historyButton.addActionListener(e -> new HistoryFrame());

        JButton comparisonButton = createActionButton(
                "COMPARE CLASSROOMS", new Color(65, 75, 68), Color.WHITE);

        comparisonButton.addActionListener(e -> new ComparisonFrame());

        reportButton = createActionButton(
                "DOWNLOAD REPORT", new Color(225, 177, 70), Color.BLACK);

        reportButton.setEnabled(false);
        reportButton.addActionListener(e -> downloadReport());

        buttonPanel.add(analyticsButton);
        buttonPanel.add(historyButton);
        buttonPanel.add(comparisonButton);
        buttonPanel.add(reportButton);

        panel.add(buttonPanel);

        return panel;
    }

    private JButton createActionButton(
            String text, Color background, Color foreground) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 5, 12, 5));

        return button;
    }

    private JPanel createResultCard(
            String titleText, JLabel valueLabel) {

        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(new Color(249, 249, 246));

        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(230, 230, 220)),
                new EmptyBorder(8, 12, 8, 12)
        ));

        JLabel title = new JLabel(titleText);
        title.setFont(new Font("Arial", Font.PLAIN, 12));
        title.setForeground(new Color(95, 95, 95));

        valueLabel.setFont(new Font("Arial", Font.BOLD, 21));
        valueLabel.setForeground(new Color(55, 55, 55));

        card.add(title, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private void detectElectricityWaste() {

        try {

            String classroom = classroomField.getText().trim();

            if (classroom.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter the classroom name.");
                return;
            }

            int lights = Integer.parseInt(lightsField.getText().trim());
            int fans = Integer.parseInt(fansField.getText().trim());

            double onHours = Double.parseDouble(
                    onHoursField.getText().trim());

            double occupiedHours = Double.parseDouble(
                    occupiedHoursField.getText().trim());

            if (lights < 0 || fans < 0 ||
                    onHours < 0 || onHours > 24 ||
                    occupiedHours < 0 || occupiedHours > 24) {

                JOptionPane.showMessageDialog(this,
                        "Counts must be non-negative and hours must be between 0 and 24.");
                return;
            }

            double dailyEnergy =
                    EnergyCalculator.calculateEnergy(
                            lights, fans, onHours);

            double dailyWaste =
                    WasteDetector.calculateWastedEnergy(
                            lights, fans, onHours, occupiedHours);

            double dailyBill =
                    EnergyCalculator.calculateDailyBill(dailyEnergy);

            double monthlyBill =
                    EnergyCalculator.calculateMonthlyBill(dailyEnergy);

            double monthlySavings =
                    EnergyCalculator.calculateMonthlySavings(dailyWaste);

            energyValue.setText(
                    String.format("%.2f kWh", dailyEnergy));

            wasteValue.setText(
                    String.format("%.2f kWh", dailyWaste));

            dailyBillValue.setText(
                    String.format("₹%.2f", dailyBill));

            monthlyBillValue.setText(
                    String.format("₹%.2f", monthlyBill));

            savingsValue.setText(
                    String.format("₹%.2f", monthlySavings));

            lastClassroom = classroom;
            lastEnergy = dailyEnergy;
            lastWaste = dailyWaste;

            lastLights = lights;
            lastFans = fans;
            lastOnHours = onHours;
            lastOccupiedHours = occupiedHours;
            lastDailyBill = dailyBill;
            lastMonthlyBill = monthlyBill;
            lastSavings = monthlySavings;

            DatabaseManager.saveRecord(
                    classroom,
                    lights,
                    fans,
                    onHours,
                    occupiedHours,
                    dailyEnergy,
                    dailyWaste
            );

            reportButton.setEnabled(true);

            if (WasteDetector.detectWaste(onHours, occupiedHours)) {

                statusPanel.setBackground(new Color(255, 239, 210));

                statusLabel.setText(
                        "<html><b>Possible Electricity Wastage Detected!</b><br>" +
                        "Classroom: " + classroom +
                        "<br>Appliances may have remained ON after classroom use." +
                        "</html>");

            } else {

                statusPanel.setBackground(new Color(225, 241, 226));

                statusLabel.setText(
                        "<html><b>No Significant Wastage Detected</b><br>" +
                        "Classroom: " + classroom +
                        "<br>Appliance ON time is within the allowed limit." +
                        "</html>");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers. Decimal hours are allowed.");
        }
    }

    private void downloadReport() {

        try {

            ReportGenerator.generate(
                    lastClassroom,
                    lastLights,
                    lastFans,
                    lastOnHours,
                    lastOccupiedHours,
                    lastEnergy,
                    lastWaste,
                    lastDailyBill,
                    lastMonthlyBill,
                    lastSavings
            );

            JOptionPane.showMessageDialog(this,
                    "Report generated successfully!\n" +
                    "The report has opened in your browser.\n\n" +
                    "Press Ctrl + P and choose Save as PDF.");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Unable to generate report:\n" + ex.getMessage(),
                    "Report Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
