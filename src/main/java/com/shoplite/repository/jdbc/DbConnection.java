
package com.shoplite.repository.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static DbConnection instance;
    private final String url;
    private final String user;
    private final String password;

    private DbConnection() {
        String envUrl = System.getenv("DB_URL");
        String envUser = System.getenv("DB_USER");
        String envPass = System.getenv("DB_PASSWORD");
        this.url = envUrl != null ? envUrl : "jdbc:postgresql://localhost:5432/shoplite";
        this.user = envUser != null ? envUser : "postgres";
        this.password = envPass != null ? envPass : "postgres";
    }

    public static synchronized DbConnection getInstance() {
        if (instance == null) {
            instance = new DbConnection();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
