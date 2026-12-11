
package ecowatt;

import java.sql.*;
import javax.swing.JOptionPane;

public class DatabaseManager {

    private static final String URL = "jdbc:sqlite:ecowatt.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS classroom_records ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "classroom TEXT NOT NULL,"
                + "lights INTEGER,"
                + "fans INTEGER,"
                + "on_hours REAL,"
                + "occupied_hours REAL,"
                + "energy REAL,"
                + "waste REAL,"
                + "record_date TEXT DEFAULT CURRENT_TIMESTAMP)";

        try (Connection con = connect();
             Statement stmt = con.createStatement()) {

            stmt.execute(sql);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Database initialization failed:\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void saveRecord(
            String classroom,
            int lights,
            int fans,
            double onHours,
            double occupiedHours,
            double energy,
            double waste) {

        String sql = "INSERT INTO classroom_records "
                + "(classroom, lights, fans, on_hours, occupied_hours, energy, waste) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, classroom);
            ps.setInt(2, lights);
            ps.setInt(3, fans);
            ps.setDouble(4, onHours);
            ps.setDouble(5, occupiedHours);
            ps.setDouble(6, energy);
            ps.setDouble(7, waste);

            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Unable to save classroom record:\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
