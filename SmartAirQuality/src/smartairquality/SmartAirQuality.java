package smartairquality;

import view.AirView;
import controller.AirController;
import service.ArduinoReader;

public class SmartAirQuality {

    public static void main(String[] args) {

        // 1️⃣ Interface
        AirView view = new AirView();

        // 2️⃣ Controller
        AirController controller = new AirController(view);

        // 3️⃣ ArduinoReader dans un THREAD
        new Thread(() -> {
            ArduinoReader.startReading(controller);
        }).start();
    }
}
