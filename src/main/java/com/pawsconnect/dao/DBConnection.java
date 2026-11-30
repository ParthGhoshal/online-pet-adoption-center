package com.pawsconnect.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Gives a JDBC connection to the H2 database (stored in the "data" folder of the project). */
public class DBConnection {

    private static final String DEFAULT_URL = "jdbc:h2:file:./data/pawsconnect;MODE=MySQL";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        // the tests set "db.url" so they use a temporary database
        String url = System.getProperty("db.url", DEFAULT_URL);
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("H2 driver not found", e);
        }
        return DriverManager.getConnection(url, USER, PASSWORD);
    }
}
