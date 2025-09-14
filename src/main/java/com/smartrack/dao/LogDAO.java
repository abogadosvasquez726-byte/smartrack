package com.smartrack.smarttrack.dao;

import com.smartrack.smarttrack.model.Log;
import com.smartrack.smarttrack.util.DBConnection;

import java.sql.*;

/**
 * DAO for Log table. Handles insertion of logs into the database.
 */
public class LogDAO {

    private static final String INSERT_LOG_SQL =
        "INSERT INTO Log (tech_id, project_name, log_content, log_timestamp, site_name) VALUES (?, ?, ?, ?, ?)";

    public boolean insertLog(Log log) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_LOG_SQL)) {

            ps.setInt(1, log.getTechId());
            ps.setString(2, log.getProjectName());
            ps.setString(3, log.getLogContent());
            ps.setTimestamp(4, Timestamp.valueOf(log.getLogTimestamp()));
            ps.setString(5, log.getSiteName());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
