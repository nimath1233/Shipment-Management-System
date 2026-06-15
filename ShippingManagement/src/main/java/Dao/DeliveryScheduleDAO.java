package Dao;

import model.DeliverySchedule;
import DBConnection.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeliveryScheduleDAO {

    public boolean addSchedule(DeliverySchedule schedule) {
        String sql = "INSERT INTO delivery_schedule (customer_name, contact_number, address, preferred_date, preferred_time_slot, delivery_status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, schedule.getCustomerName());
            stmt.setString(2, schedule.getContactNumber());
            stmt.setString(3, schedule.getAddress());
            stmt.setDate(4, schedule.getPreferredDate());
            stmt.setString(5, schedule.getPreferredTimeSlot());
            stmt.setString(6, schedule.getDeliveryStatus());

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<DeliverySchedule> getAllSchedules() {
        List<DeliverySchedule> schedules = new ArrayList<>();
        String sql = "SELECT * FROM delivery_schedule";

        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                DeliverySchedule schedule = new DeliverySchedule();
                schedule.setScheduleId(rs.getInt("schedule_id"));
                schedule.setCustomerName(rs.getString("customer_name"));
                schedule.setContactNumber(rs.getString("contact_number"));
                schedule.setAddress(rs.getString("address"));
                schedule.setPreferredDate(rs.getDate("preferred_date"));
                schedule.setPreferredTimeSlot(rs.getString("preferred_time_slot"));
                schedule.setDeliveryStatus(rs.getString("delivery_status"));
                schedules.add(schedule);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return schedules;
    }

    public boolean updateStatus(int scheduleId, String newStatus) {
        String sql = "UPDATE delivery_schedule SET delivery_status = ? WHERE schedule_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newStatus);
            stmt.setInt(2, scheduleId);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteSchedule(int scheduleId) {
        String sql = "DELETE FROM delivery_schedule WHERE schedule_id=?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, scheduleId);
            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
