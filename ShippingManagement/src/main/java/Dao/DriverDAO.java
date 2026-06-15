package Dao;

import model.Driver;
import DBConnection.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DriverDAO {

    public boolean addDriver(Driver driver) {
        String sql = "INSERT INTO drivers (name, phone, email, available, shipment_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, driver.getName());
            stmt.setString(2, driver.getPhone());
            stmt.setString(3, driver.getEmail());
            stmt.setBoolean(4, driver.isAvailable());
            if (driver.getShipmentId() != null) {
                stmt.setInt(5, driver.getShipmentId());
            } else {
                stmt.setNull(5, Types.INTEGER);
            }

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Driver> getAllDrivers() {
        List<Driver> list = new ArrayList<>();
        String sql = "SELECT * FROM drivers";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Driver d = new Driver();
                d.setId(rs.getInt("id"));
                d.setName(rs.getString("name"));
                d.setPhone(rs.getString("phone"));
                d.setEmail(rs.getString("email"));
                d.setAvailable(rs.getBoolean("available"));
                int shipmentId = rs.getInt("shipment_id");
                if (!rs.wasNull()) {
                    d.setShipmentId(shipmentId);
                } else {
                    d.setShipmentId(null);
                }
                list.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateDriver(Driver driver) {
        String sql = "UPDATE drivers SET name=?, phone=?, email=?, available=?, shipment_id=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, driver.getName());
            stmt.setString(2, driver.getPhone());
            stmt.setString(3, driver.getEmail());
            stmt.setBoolean(4, driver.isAvailable());
            if (driver.getShipmentId() != null) {
                stmt.setInt(5, driver.getShipmentId());
            } else {
                stmt.setNull(5, Types.INTEGER);
            }
            stmt.setInt(6, driver.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteDriver(int id) {
        String sql = "DELETE FROM drivers WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Driver getDriverById(int id) {
        String sql = "SELECT * FROM drivers WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Driver d = new Driver();
                    d.setId(rs.getInt("id"));
                    d.setName(rs.getString("name"));
                    d.setPhone(rs.getString("phone"));
                    d.setEmail(rs.getString("email"));
                    d.setAvailable(rs.getBoolean("available"));
                    int shipmentId = rs.getInt("shipment_id");
                    if (!rs.wasNull()) {
                        d.setShipmentId(shipmentId);
                    } else {
                        d.setShipmentId(null);
                    }
                    return d;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Assign shipment to driver (sets shipment_id and sets available = false)
    public boolean assignShipmentToDriver(int driverId, int shipmentId) {
        String sql = "UPDATE drivers SET shipment_id = ?, available = FALSE WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, shipmentId);
            stmt.setInt(2, driverId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Unassign shipment (sets shipment_id to null and available to true)
    public boolean unassignShipmentFromDriver(int driverId) {
        String sql = "UPDATE drivers SET shipment_id = NULL, available = TRUE WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, driverId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
