package com.smartrack.smarttrack.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class for managing database connections.
 * <p>
 * Provides a centralized way to obtain JDBC connections to the MySQL database.
 * All DAOs should use this class to get a Connection instance.
 * </p>
 */
public class DBConnection {

    /** JDBC URL for the MySQL database */
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/smartrack";

    /** Database username */
    private static final String JDBC_USERNAME = "root";

    /** Database password */
    private static final String JDBC_PASSWORD = "password";

    /**
     * Obtains a new database connection.
     * <p>
     * This method should be used by DAOs to interact with the database.
     * Make sure to close the connection after use to avoid resource leaks.
     * </p>
     *
     * @return a new {@link Connection} object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, JDBC_USERNAME, JDBC_PASSWORD);
    }
}
