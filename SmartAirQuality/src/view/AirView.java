package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Mesure;

// JFreeChart
import org.jfree.chart.*;
import org.jfree.data.xy.*;

public class AirView extends JFrame {

    // ================= CARDS =================
    private JLabel lblTempValue = new JLabel("-- °C");
    private JLabel lblHumValue  = new JLabel("-- %");
    private JLabel lblPollValue = new JLabel("-- ppm");

    // ================= TABLE =================
    public DefaultTableModel model;
    public JTable table;

    // ================= CHARTS =================
    private XYSeries tempSeries = new XYSeries("Température");
    private XYSeries humSeries  = new XYSeries("Humidité");
    private XYSeries pollSeries = new XYSeries("Pollution");

    private int timeIndex = 0;

    // ================= BUTTONS =================
    public JButton btnAlertes   = new JButton("🔔 Alertes");
   

    public AirView() {
        setTitle("Smart Air Quality Monitor");
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(createCardsPanel(), BorderLayout.NORTH);
        add(createChartsPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }

    // ================= CARDS =================
    private JPanel createCardsPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(createCard("Température", lblTempValue, new Color(255, 140, 0)));
        panel.add(createCard("Humidité", lblHumValue, new Color(0, 150, 255)));
        panel.add(createCard("Pollution", lblPollValue, new Color(180, 0, 0)));

        return panel;
    }

    private JPanel createCard(String title, JLabel value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));

        value.setForeground(Color.WHITE);
        value.setFont(new Font("Arial", Font.BOLD, 28));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    // ================= CHARTS =================
    private JPanel createChartsPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3));

        panel.add(createChart(tempSeries, "Température (°C)"));
        panel.add(createChart(humSeries, "Humidité (%)"));
        panel.add(createChart(pollSeries, "Pollution (ppm)"));

        return panel;
    }

    private ChartPanel createChart(XYSeries series, String title) {
        XYSeriesCollection dataset = new XYSeriesCollection(series);
        JFreeChart chart = ChartFactory.createXYLineChart(
                title,
                "Temps",
                title,
                dataset
        );
        return new ChartPanel(chart);
    }

    // ================= TABLE + BUTTONS =================
    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] cols = {"ID", "Temp", "Humidité", "Pollution", "État", "Date"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(btnAlertes);
        add(bottomPanel, BorderLayout.PAGE_END);

        
       

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    // ================= UPDATE DASHBOARD =================
    public void updateDashboard(Mesure m) {

        lblTempValue.setText(m.getTemperature() + " °C");
        lblHumValue.setText(m.getHumidite() + " %");
        lblPollValue.setText(m.getPollution() + " ppm");

        tempSeries.add(timeIndex, m.getTemperature());
        humSeries.add(timeIndex, m.getHumidite());
        pollSeries.add(timeIndex, m.getPollution());
        timeIndex++;

        model.addRow(new Object[]{
                m.getId(),
                m.getTemperature(),
                m.getHumidite(),
                m.getPollution(),
                m.getEtat(),
                m.getDate()
        });
    }
    public void addMesureToCharts(Mesure m) {
    tempSeries.add(timeIndex, m.getTemperature());
    humSeries.add(timeIndex, m.getHumidite());
    pollSeries.add(timeIndex, m.getPollution());
    timeIndex++;
}

}
