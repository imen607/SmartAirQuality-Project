package model;
import java.sql.Timestamp;
public class Mesure {

    private int id;
    private double temperature;
    private double humidite;
    private int pollution;
    private String etat;
    private Timestamp date;

    // 🔹 Constructeur vide
    public Mesure() {
    }

    // 🔹 Constructeur avec paramètres
    public Mesure(double temperature, double humidite, int pollution) {
        this.temperature = temperature;
        this.humidite = humidite;
        this.pollution = pollution;
        calculEtat();
    }

    // 🔹 Méthode pour calculer l’état de l’air
    public void calculEtat() {
        if (pollution > 400 || temperature > 40) {
            etat = "DANGEREUX";
        } else {
            etat = "NORMAL";
        }
    }

    // 🔹 Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
        calculEtat();
    }

    public double getHumidite() {
        return humidite;
    }

    public void setHumidite(double humidite) {
        this.humidite = humidite;
    }

    public int getPollution() {
        return pollution;
    }

    public void setPollution(int pollution) {
        this.pollution = pollution;
        calculEtat();
    }

    public String getEtat() {
        return etat;
    }

    public Timestamp getDate() { return date; }
    public void setDate(Timestamp date) { this.date = date; }
}
