package Dao;

import model.DeliveryPersonnel;
import DBConnection.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeliveryPersonnelDAO {

    public boolean addPersonnel(DeliveryPersonnel personnel) {
        Connection conn = null;
        PreparedStatement stmt = null;
        String sql = "INSERT INTO delivery_personnel (name, email, phone, assigned_route, availability_status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try {
            conn = DBConnection.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, personnel.getName());
            stmt.setString(2, personnel.getEmail());
            stmt.setString(3, personnel.getPhone());
            stmt.setString(4, personnel.getAssignedRoute());
            stmt.setString(5, personnel.getAvailabilityStatus());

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

    public List<DeliveryPersonnel> getAllPersonnel() {
        List<DeliveryPersonnel> personnelList = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM delivery_personnel";

        try {
            conn = DBConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                DeliveryPersonnel personnel = new DeliveryPersonnel();
                personnel.setId(rs.getInt("id"));
                personnel.setName(rs.getString("name"));
                personnel.setEmail(rs.getString("email"));
                personnel.setPhone(rs.getString("phone"));
                personnel.setAssignedRoute(rs.getString("assigned_route"));
                personnel.setAvailabilityStatus(rs.getString("availability_status"));

                personnelList.add(personnel);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            DBConnection.closeConnection(conn);
        }

        return personnelList;
    }

    public boolean updatePersonnel(DeliveryPersonnel personnel) {
        Connection conn = null;
        PreparedStatement stmt = null;
        String sql = "UPDATE delivery_personnel SET name=?, email=?, phone=?, assigned_route=?, availability_status=? WHERE id=?";

        try {
            conn = DBConnection.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, personnel.getName());
            stmt.setString(2, personnel.getEmail());
            stmt.setString(3, personnel.getPhone());
            stmt.setString(4, personnel.getAssignedRoute());
            stmt.setString(5, personnel.getAvailabilityStatus());
            stmt.setInt(6, personnel.getId());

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

    public boolean deletePersonnel(int id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        String sql = "DELETE FROM delivery_personnel WHERE id=?";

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

    public DeliveryPersonnel getPersonnelById(int id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM delivery_personnel WHERE id=?";

        try {
            conn = DBConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                DeliveryPersonnel personnel = new DeliveryPersonnel();
                personnel.setId(rs.getInt("id"));
                personnel.setName(rs.getString("name"));
                personnel.setEmail(rs.getString("email"));
                personnel.setPhone(rs.getString("phone"));
                personnel.setAssignedRoute(rs.getString("assigned_route"));
                personnel.setAvailabilityStatus(rs.getString("availability_status"));

                return personnel;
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
