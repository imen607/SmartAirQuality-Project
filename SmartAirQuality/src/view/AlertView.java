package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import model.DBConnection;

public class AlertView extends JFrame {

    public AlertView() {

        setTitle("Historique des Alertes");
        setSize(600, 400);
        setLocationRelativeTo(null);

        String[] cols = {"ID", "Type", "Valeur", "Message", "Date"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM alertes ORDER BY date DESC");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("type"),
                    rs.getDouble("valeur"),
                    rs.getString("message"),
                    rs.getTimestamp("date")
                });
            }
        } catch (Exception e) {
            System.out.println("Erreur alertes");
        }

        add(new JScrollPane(table));
        setVisible(true);
    }
}
