
package ecowatt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ComparisonFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private DefaultTableModel model;

    public ComparisonFrame() {

        setTitle("EcoWatt - Classroom Comparison");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "Classroom Energy Comparison",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 15, 10));

        add(heading, BorderLayout.NORTH);

        String[] columns = {
            "Classroom",
            "Total Analyses",
            "Total Energy (kWh)",
            "Total Wastage (kWh)",
            "Estimated Waste Cost (₹)"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(32);
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12));

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton refreshButton = new JButton("REFRESH COMPARISON");
        refreshButton.addActionListener(e -> loadComparison());

        JPanel bottom = new JPanel();
        bottom.add(refreshButton);

        add(bottom, BorderLayout.SOUTH);

        loadComparison();

        setVisible(true);
    }

    private void loadComparison() {

        model.setRowCount(0);

        String sql =
                "SELECT classroom, COUNT(*) AS total_records, " +
                "SUM(energy) AS total_energy, " +
                "SUM(waste) AS total_waste " +
                "FROM classroom_records " +
                "GROUP BY classroom ORDER BY total_waste DESC";

        try (Connection con = DatabaseManager.connect();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                double waste = rs.getDouble("total_waste");

                Object[] row = {
                    rs.getString("classroom"),
                    rs.getInt("total_records"),
                    String.format("%.2f",
                            rs.getDouble("total_energy")),
                    String.format("%.2f", waste),
                    String.format("₹%.2f", waste * 8.0)
                };

                model.addRow(row);
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this,
                        "No classroom records available yet.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Comparison error: " + e.getMessage());
        }
    }
}
