package SmartPhidgets;

import com.phidget22.*;

public class Temperature {

    public static void main(String[] args) throws Exception {

        //Create
        HumiditySensor humiditySensor = new HumiditySensor();
        TemperatureSensor temperatureSensor = new TemperatureSensor();

        //Open
        humiditySensor.open(1000);
        temperatureSensor.open(1000);

        //Use your Phidgets
        while (true) {
            double humidity = humiditySensor.getHumidity();
            double temperature = temperatureSensor.getTemperature();

            if (humidity > 30) {
                System.out.println("Humidity: " + humidity + " %RH");
            } else if (humidity < 30) {
                System.out.println("Humidity is low");
            }

            if (temperature > 21) {
                System.out.println("Temperature: " + temperature + " °C");
            } else if (temperature < 21) {
                System.out.println("Room is too cold");
            }

            Thread.sleep(1500);
        }
    }
}
