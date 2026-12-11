
package ecowatt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class HistoryFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private DefaultTableModel model;

    public HistoryFrame() {

        setTitle("EcoWatt - Classroom History");
        setSize(950, 550);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "Previous Classroom Energy Records",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 10, 10));

        add(heading, BorderLayout.NORTH);

        String[] columns = {
            "ID", "Classroom", "Lights", "Fans",
            "ON Hours", "Occupied Hours",
            "Energy (kWh)", "Waste (kWh)", "Date"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12));

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton refreshButton = new JButton("REFRESH RECORDS");
        refreshButton.addActionListener(e -> loadRecords());

        JPanel bottom = new JPanel();
        bottom.add(refreshButton);

        add(bottom, BorderLayout.SOUTH);

        loadRecords();

        setVisible(true);
    }

    private void loadRecords() {

        model.setRowCount(0);

        String sql = "SELECT * FROM classroom_records ORDER BY id DESC";

        try (Connection con = DatabaseManager.connect();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("classroom"),
                    rs.getInt("lights"),
                    rs.getInt("fans"),
                    rs.getDouble("on_hours"),
                    rs.getDouble("occupied_hours"),
                    String.format("%.2f", rs.getDouble("energy")),
                    String.format("%.2f", rs.getDouble("waste")),
                    rs.getString("record_date")
                };

                model.addRow(row);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Unable to load records: " + e.getMessage());
        }
    }
}
