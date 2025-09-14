package com.smartrack.smarttrack.dao;

import com.smartrack.smarttrack.model.Tech;
import com.smartrack.smarttrack.util.DBConnection;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
public class TechDAO {

    private static final String VALIDATE_QUERY =
            "SELECT * FROM Tech WHERE tech_email=? AND tech_password=?";

    public Tech validateLogin(String email, String password) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(VALIDATE_QUERY)) {

            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Tech tech = new Tech();
                tech.setTechId(rs.getInt("tech_id"));
                tech.setTechFirstName(rs.getString("tech_first_name"));
                tech.setTechLastName(rs.getString("tech_last_name"));
                tech.setTechEmail(rs.getString("tech_email"));
                tech.setTechPassword(rs.getString("tech_password"));
                tech.setManagerId(rs.getInt("manager_id"));
                return tech;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insertTech(Tech tech) {
        String sql = "INSERT INTO Tech (tech_first_name, tech_last_name, tech_email, tech_password, manager_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, tech.getTechFirstName());
            ps.setString(2, tech.getTechLastName());
            ps.setString(3, tech.getTechEmail());
            ps.setString(4, tech.getTechPassword());
            ps.setInt(5, tech.getManagerId());

            int rowsInserted = ps.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
