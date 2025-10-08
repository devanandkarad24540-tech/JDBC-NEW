package com.sunbeam;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbUtil {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/jdbcPractice";
    private static final String DB_USER = "W2_93064_Devanandkarad"; // Replace with your MySQL username
    private static final String DB_PASSWORD = "manager"; // Replace with your MySQL password


    public static Connection getConnection() throws Exception{
        Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        return con;
    }
}
