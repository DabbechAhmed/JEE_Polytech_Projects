package fr.univtours.polytech.tpeval.dao;

import fr.univtours.polytech.tpeval.model.GymClass;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

@Stateless
public class GymClassDAOImpl implements GymClassDAO{

    @Resource(lookup = "java:/GymDS")
    private DataSource dataSource;
    private Connection getConnection() throws SQLException {
       return dataSource.getConnection();
    }

    @Override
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

    @Override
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

    @Override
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

    @Override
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