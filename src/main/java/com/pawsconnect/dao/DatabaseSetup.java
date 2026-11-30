package com.pawsconnect.dao;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Creates the tables (schema.sql) and adds sample data (data.sql) the first time the app runs. */
public class DatabaseSetup {

    public static void init() throws SQLException, IOException {
        try (Connection con = DBConnection.getConnection()) {
            runScript(con, "/schema.sql");

            // only add sample data if there are no users yet
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM users")) {
                rs.next();
                if (rs.getInt(1) == 0) {
                    runScript(con, "/data.sql");
                }
            }
        }
    }

    // reads a .sql file and runs each statement (statements end with ;)
    private static void runScript(Connection con, String fileName) throws SQLException, IOException {
        InputStream in = DatabaseSetup.class.getResourceAsStream(fileName);
        if (in == null) {
            throw new IOException("Could not find " + fileName);
        }

        StringBuilder text = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in, "UTF-8"))) {
            String line;
            while ((line = br.readLine()) != null) {
                text.append(line).append("\n");
            }
        }

        for (String sql : text.toString().split(";")) {
            if (sql.trim().isEmpty()) {
                continue;
            }
            try (Statement st = con.createStatement()) {
                st.execute(sql);
            }
        }
    }
}
