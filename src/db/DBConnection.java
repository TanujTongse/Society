package db;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class DBConnection {
    private static final String DB_NAME = "society";
    private static final String DB_URL = "jdbc:mysql://localhost:3309/";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "T@nuj29";

    public static Connection getCon() {
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Extra params for authentication + timezone
            String PARAMS = "?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC&authenticationPlugin=mysql_native_password";

            // First connect without DB to check/create database
            Connection con = DriverManager.getConnection(
                DB_URL + PARAMS,
                DB_USERNAME,
                DB_PASSWORD
            );

            // If DB doesn't exist, create it
            if (!databaseExists(con, DB_NAME)) {
                createDatabase(con, DB_NAME);
            }

            // Now connect to the actual DB
            con = DriverManager.getConnection(
                DB_URL + DB_NAME + PARAMS,
                DB_USERNAME,
                DB_PASSWORD
            );

            return con;

        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    private static boolean databaseExists(Connection con, String dbName) throws Exception {
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SHOW DATABASES LIKE '" + dbName + "'");
        return rs.next();
    }

    private static void createDatabase(Connection con, String dbName) throws Exception {
        Statement stmt = con.createStatement();
        stmt.executeUpdate("CREATE DATABASE " + dbName);
        System.out.println("Database '" + dbName + "' created successfully");
    }
}
