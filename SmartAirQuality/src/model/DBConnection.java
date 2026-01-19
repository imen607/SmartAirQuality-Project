package model;

import java.sql.*;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/smartair?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASSWORD = ""; // ⚠️ change ça

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("❌ Erreur de connexion MySQL");
            e.printStackTrace();
            return null;
        }
    }
}
