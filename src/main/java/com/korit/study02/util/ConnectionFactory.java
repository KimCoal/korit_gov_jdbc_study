package com.korit.study02.util;

import com.korit.study02.config.DBconfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DBconfig.URL,DBconfig.USERNAME, DBconfig.PASSWORD);
    }

}