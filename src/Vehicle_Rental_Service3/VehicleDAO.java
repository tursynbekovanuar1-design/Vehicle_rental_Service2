package Vehicle_Rental_Service3;

import java.sql.*;
import java.util.*;

public class VehicleDAO {


    public void addVehicle(Vehicle v) throws SQLException {
        String sql = "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DataBaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, v.getId());
            ps.setString(2, v.getBrand());
            ps.setString(3, v.getModel());
            ps.setDouble(4, v.getPricePerDay());
            ps.setBoolean(5, v.isAvailable());
            ps.executeUpdate();
        }
    }


    public List<Vehicle> getAllVehicles() throws SQLException {
        List<Vehicle> list = new ArrayList<>();
        String sql = "SELECT * FROM vehicles";

        try (Connection c = DataBaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Vehicle v = new Vehicle(
                        rs.getString("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getDouble("price_per_day")
                );
                v.setAvailable(rs.getBoolean("available"));
                list.add(v);
            }
        }
        return list;
    }


    public void updateAvailability(String id, boolean available) throws SQLException {
        String sql = "UPDATE vehicles SET available=? WHERE id=?";

        try (Connection c = DataBaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBoolean(1, available);
            ps.setString(2, id);
            ps.executeUpdate();
        }
    }


    public void deleteVehicle(String id) throws SQLException {
        String sql = "DELETE FROM vehicles WHERE id=?";

        try (Connection c = DataBaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, id);
            ps.executeUpdate();
        }
    }
}
