package com.learner.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    public static Connection getConnection() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/LearnerDB";
        String user = "root";
        String password = "Saran@17";

        return DriverManager.getConnection(url, user, password);
    }
}