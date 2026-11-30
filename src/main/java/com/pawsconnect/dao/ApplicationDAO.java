package com.pawsconnect.dao;

import com.pawsconnect.model.Application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {

    public void add(int userId, int petId, String message) throws SQLException {
        String sql = "INSERT INTO applications (user_id, pet_id, message) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, petId);
            ps.setString(3, message);
            ps.executeUpdate();
        }
    }

    // to stop the same user applying for the same pet again
    public boolean hasApplied(int userId, int petId) throws SQLException {
        String sql = "SELECT id FROM applications WHERE user_id = ? AND pet_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, petId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private Application mapRow(ResultSet rs) throws SQLException {
        Application a = new Application();
        a.setId(rs.getInt("id"));
        a.setUserId(rs.getInt("user_id"));
        a.setPetId(rs.getInt("pet_id"));
        a.setMessage(rs.getString("message"));
        a.setStatus(rs.getString("status"));
        a.setPetName(rs.getString("pet_name"));
        a.setUserName(rs.getString("user_name"));
        return a;
    }

    private static final String SELECT_JOIN =
        "SELECT a.*, p.name AS pet_name, u.name AS user_name " +
        "FROM applications a " +
        "JOIN pets p ON a.pet_id = p.id " +
        "JOIN users u ON a.user_id = u.id ";

    public List<Application> getByUser(int userId) throws SQLException {
        List<Application> list = new ArrayList<>();
        String sql = SELECT_JOIN + "WHERE a.user_id = ? ORDER BY a.id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public List<Application> getAll() throws SQLException {
        List<Application> list = new ArrayList<>();
        String sql = SELECT_JOIN + "ORDER BY a.id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    /** Approve or reject. If approved, the pet is marked as Adopted. */
    public void updateStatus(int applicationId, String status) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            try (PreparedStatement ps = con.prepareStatement("UPDATE applications SET status = ? WHERE id = ?")) {
                ps.setString(1, status);
                ps.setInt(2, applicationId);
                ps.executeUpdate();
            }
            if ("Approved".equals(status)) {
                String sql = "UPDATE pets SET status = 'Adopted' " +
                             "WHERE id = (SELECT pet_id FROM applications WHERE id = ?)";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, applicationId);
                    ps.executeUpdate();
                }
            }
        }
    }
}
