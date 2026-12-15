package fr.univtours.polytech.tpeval.dao;

import fr.univtours.polytech.tpeval.model.GymClass;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GymClassDAO {

    private static final String URL = "jdbc:mysql://localhost:3006/gymdb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "root"; // Mettez votre mot de passe MySQL ici

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL introuvable", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<GymClass> findAll() {
        List<GymClass> list = new ArrayList<>();
        String sql = "SELECT * FROM gym_class";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public GymClass findById(int id) {
        String sql = "SELECT * FROM gym_class WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean decrementSpots(int id) {
        String sql = "UPDATE gym_class SET available_spots = available_spots - 1 WHERE id = ? AND available_spots > 0";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean incrementSpots(int id) {
        String sql = "UPDATE gym_class SET available_spots = available_spots + 1 WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private GymClass mapRow(ResultSet rs) throws SQLException {
        GymClass gc = new GymClass();
        gc.setId(rs.getInt("id"));
        gc.setName(rs.getString("name"));
        gc.setCoach(rs.getString("coach"));
        gc.setSchedule(rs.getString("schedule"));
        gc.setCategory(rs.getString("category"));
        gc.setAvailableSpots(rs.getInt("available_spots"));
        gc.setDescription(rs.getString("description"));
        return gc;
    }
}