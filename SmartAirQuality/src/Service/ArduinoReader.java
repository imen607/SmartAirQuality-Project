package service;

import com.fazecast.jSerialComm.SerialPort;
import controller.AirController;

import java.util.Scanner;

public class ArduinoReader {

    public static void startReading(AirController controller) {

        SerialPort port = SerialPort.getCommPort("COM3"); // ⚠️ vérifie COM
        port.setBaudRate(9600);

        // ✅ TRÈS IMPORTANT
        port.setComPortTimeouts(
                SerialPort.TIMEOUT_SCANNER,
                0,
                0
        );

        if (!port.openPort()) {
            System.out.println("❌ Arduino non connecté");
            return;
        }

        System.out.println("✅ Arduino connecté");

        Scanner scanner = new Scanner(port.getInputStream());

        double temp = 0;
        double hum = 0;
        int pollution = 0;

        try {
            while (true) {
                if (!scanner.hasNextLine()) continue;

                String line = scanner.nextLine().trim();

                // 🔍 DEBUG OBLIGATOIRE
                System.out.println("📥 Reçu : " + line);

                if (line.startsWith("Temperature:")) {
                    temp = Double.parseDouble(line.split(":")[1]);
                }
                else if (line.startsWith("Humidite:")) {
                    hum = Double.parseDouble(line.split(":")[1]);
                }
                else if (line.startsWith("Pollution:")) {
                    pollution = Integer.parseInt(
    line.split(":")[1].replaceAll("[^0-9]", "")
);


                    // 🚀 DONNÉES COMPLÈTES → UI + DB
                    controller.onNewData(temp, hum, pollution);
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Erreur lecture Arduino : " + e.getMessage());
        }
    }
}
