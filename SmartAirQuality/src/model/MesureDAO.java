package model;

import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class MesureDAO {

    private Connection con;

    // 🔹 Constructeur
    public MesureDAO() {
        con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("❌ Connexion DB échouée");
        } else {
            System.out.println("✅ Connexion DB réussie");
        }
    }

    // ➕ Ajouter une mesure + récupérer l'ID auto_increment
    public void ajouter(Mesure m) {

        String sql = """
            INSERT INTO air_quality (temperature, humidite, pollution, etat)
            VALUES (?, ?, ?, ?)
        """;

        try (PreparedStatement ps =
                 con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDouble(1, m.getTemperature());
            ps.setDouble(2, m.getHumidite());
            ps.setInt(3, m.getPollution());
            ps.setString(4, m.getEtat());

            ps.executeUpdate();

            // 🔑 Récupérer l'ID généré
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                m.setId(rs.getInt(1));
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur ajout : " + e.getMessage());
        }
    }

    // 📋 Charger toutes les mesures dans la JTable
    public void remplirTable(DefaultTableModel model) {

        model.setRowCount(0); // vider la table

        String sql = "SELECT * FROM air_quality ORDER BY id DESC";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getDouble("temperature"),
                    rs.getDouble("humidite"),
                    rs.getInt("pollution"),
                    rs.getString("etat"),
                    rs.getTimestamp("date")
                });
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur affichage : " + e.getMessage());
        }
    }

    // ❌ Supprimer une mesure par ID
    public void supprimer(int id) {

        String sql = "DELETE FROM air_quality WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Erreur suppression : " + e.getMessage());
        }
    }
    public ResultSet getAllMesures() throws SQLException {
    String sql = "SELECT * FROM air_quality ORDER BY id ASC";
    Statement st = con.createStatement();
    return st.executeQuery(sql);
}

}
