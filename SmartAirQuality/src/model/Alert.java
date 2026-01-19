package model;

import java.sql.*;

public class Alert {

    private Connection con = DBConnection.getConnection();

    public void ajouterAlerte(String type, double valeur, String message) {

        String sql = """
            INSERT INTO alertes(type, valeur, message)
            VALUES (?, ?, ?)
        """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, type);
            ps.setDouble(2, valeur);
            ps.setString(3, message);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur alerte : " + e.getMessage());
        }
    }
}
