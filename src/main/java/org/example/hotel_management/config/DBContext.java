package org.example.hotel_management.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBContext {
    private final String serverName = "localhost";
    private final String dbName = "hotel_management";
    private final String port = "3306";
    private final String userID = "root";
    private final String password = "23042003";

    public Connection getConnection() throws Exception {
        String url = "jdbc:mysql://" + serverName + ":" + port + "/" + dbName
                + "?useSSL=false&serverTimezone=UTC";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, userID, password);
    }

}
