package Dao;

import model.Shipment;
import DBConnection.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShipmentDAO {
    public boolean addShipment(Shipment shipment) {
        Connection conn = null;
        PreparedStatement stmt = null;
        String sql = "INSERT INTO shipments (customer_name, customer_email, tracking_number, " +
                "package_description, status, shipping_date) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            conn = DBConnection.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, shipment.getCustomerName());
            stmt.setString(2, shipment.getCustomerEmail());
            stmt.setString(3, shipment.getTrackingNumber());
            stmt.setString(4, shipment.getPackageDescription());
            stmt.setString(5, shipment.getStatus());
            stmt.setDate(6, new java.sql.Date(shipment.getShippingDate().getTime()));

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            DBConnection.closeConnection(conn);
        }
    }

    public List<Shipment> getAllShipments() {
        List<Shipment> shipments = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM shipments";

        try {
            conn = DBConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Shipment shipment = new Shipment();
                shipment.setId(rs.getInt("id"));
                shipment.setCustomerName(rs.getString("customer_name"));
                shipment.setCustomerEmail(rs.getString("customer_email"));
                shipment.setTrackingNumber(rs.getString("tracking_number"));
                shipment.setPackageDescription(rs.getString("package_description"));
                shipment.setStatus(rs.getString("status"));
                shipment.setShippingDate(rs.getDate("shipping_date"));

                shipments.add(shipment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            DBConnection.closeConnection(conn);
        }
        return shipments;
    }

    public boolean updateShipment(Shipment shipment) {
        Connection conn = null;
        PreparedStatement stmt = null;
        String sql = "UPDATE shipments SET status=? WHERE id=?";

        try {
            conn = DBConnection.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, shipment.getStatus());
            stmt.setInt(2, shipment.getId());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            DBConnection.closeConnection(conn);
        }
    }

    public boolean deleteShipment(int id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        String sql = "DELETE FROM shipments WHERE id=?";

        try {
            conn = DBConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            DBConnection.closeConnection(conn);
        }
    }

    public Shipment getShipmentById(int id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM shipments WHERE id=?";

        try {
            conn = DBConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                Shipment shipment = new Shipment();
                shipment.setId(rs.getInt("id"));
                shipment.setCustomerName(rs.getString("customer_name"));
                shipment.setCustomerEmail(rs.getString("customer_email"));
                shipment.setTrackingNumber(rs.getString("tracking_number"));
                shipment.setPackageDescription(rs.getString("package_description"));
                shipment.setStatus(rs.getString("status"));
                shipment.setShippingDate(rs.getDate("shipping_date"));
                return shipment;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            DBConnection.closeConnection(conn);
        }
        return null;
    }
}
