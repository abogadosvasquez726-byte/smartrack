package com.smartrack.smarttrack.dao;

import com.smartrack.smarttrack.model.Manager;
import com.smartrack.smarttrack.util.DBConnection;
import org.springframework.stereotype.Repository;

import java.sql.*;

/**
 * Data Access Object (DAO) for Manager entities.
 * Handles database operations such as login validation and insertion.
 */
@Repository
public class ManagerDAO {

    private static final String VALIDATE_QUERY =
            "SELECT * FROM Manager WHERE manager_email=? AND manager_password=?";

    public Manager validateLogin(String email, String password) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(VALIDATE_QUERY)) {

            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Manager manager = new Manager();
                manager.setManagerId(rs.getInt("manager_id"));
                manager.setManagerFirstName(rs.getString("manager_first_name"));
                manager.setManagerLastName(rs.getString("manager_last_name"));
                manager.setManagerEmail(rs.getString("manager_email"));
                manager.setManagerPassword(rs.getString("manager_password"));
                return manager;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insertManager(Manager manager) {
        String sql = "INSERT INTO Manager (manager_first_name, manager_last_name, manager_email, manager_password) VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, manager.getManagerFirstName());
            ps.setString(2, manager.getManagerLastName());
            ps.setString(3, manager.getManagerEmail());
            ps.setString(4, manager.getManagerPassword());

            int rowsInserted = ps.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
