
package ecowatt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseManager {

    private static final String URL = "jdbc:sqlite:ecowatt.db";

    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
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
            System.out.println("Database ready!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void saveRecord(String classroom, int lights,
            int fans, double onHours, double occupiedHours,
            double energy, double waste) {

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
            System.out.println("Classroom record saved!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
