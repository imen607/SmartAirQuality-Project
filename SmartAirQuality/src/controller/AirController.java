package controller;

import javax.swing.SwingUtilities;
import view.AirView;
import view.AlertView;
import model.Mesure;
import model.MesureDAO;
import model.Alert;

public class AirController {

    private AirView view;
    private MesureDAO dao;
    private Alert alert;

    public AirController(AirView view) {
        this.view = view;
        this.dao = new MesureDAO();
        this.alert = new Alert();

        // 🔹 Charger l’historique au démarrage
        loadHistorique();

        // 🔔 LISTENER DU BOUTON ALERTES (ICI EXACTEMENT 👇)
        view.btnAlertes.addActionListener(e -> {
            new AlertView();
        });
    }

    // 🔹 Appelée par ArduinoReader
    public void onNewData(double temp, double hum, int pollution) {

        Mesure m = new Mesure(temp, hum, pollution);

        // 1️⃣ Enregistrer en base
        dao.ajouter(m);

        // 2️⃣ Mettre à jour l’interface (thread-safe)
        SwingUtilities.invokeLater(() -> {
            view.updateDashboard(m);
        });

        // 🚨 GESTION DES ALERTES
        if (pollution > 400) {
            alert.ajouterAlerte(
                "Pollution",
                pollution,
                "Pollution dangereuse détectée"
            );
        }

        if (temp > 40) {
            alert.ajouterAlerte(
                "Température",
                temp,
                "Température critique"
            );
        }
    }

    // 🔹 Charger l’historique depuis la DB
    public void loadHistorique() {
        SwingUtilities.invokeLater(() -> {
            dao.remplirTable(view.model);
        });
    }
}
