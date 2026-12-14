package gs;

import com.phidget22.DigitalInput;
import com.phidget22.DigitalOutput;

public class TugOfWar {

    public static void main(String[] args) throws Exception {
        // Create objects
        DigitalInput redButton = new DigitalInput();
        DigitalOutput redLED = new DigitalOutput();
        DigitalInput greenButton = new DigitalInput();
        DigitalOutput greenLED = new DigitalOutput();

        // Address objects (standard Getting Started Kit ports)
        redButton.setHubPort(0);
        redButton.setIsHubPortDevice(true);

        redLED.setHubPort(1);
        redLED.setIsHubPortDevice(true);

        greenButton.setHubPort(5);
        greenButton.setIsHubPortDevice(true);

        greenLED.setHubPort(4);
        greenLED.setIsHubPortDevice(true);

        // Open devices
        redButton.open(1000);
        redLED.open(1000);
        greenButton.open(1000);
        greenLED.open(1000);

        int redCount = 0;
        int greenCount = 0;
        boolean redPressed = false;
        boolean greenPressed = false;

        System.out.println("Tug of War started! First to 10 presses wins.");

        // Game loop
        while (redCount < 10 && greenCount < 10) {
            boolean currentRed = redButton.getState();
            boolean currentGreen = greenButton.getState();

            if (currentRed && !redPressed) {
                redCount++;
                System.out.println("Red: " + redCount + " | Green: " + greenCount);
            }
            if (currentGreen && !greenPressed) {
                greenCount++;
                System.out.println("Red: " + redCount + " | Green: " + greenCount);
            }

            redPressed = currentRed;
            greenPressed = currentGreen;

            Thread.sleep(15);
        }

        // Flash both LEDs once
        redLED.setState(true);
        greenLED.setState(true);
        Thread.sleep(500);
        redLED.setState(false);
        greenLED.setState(false);
        Thread.sleep(500);

        // Determine winner and flash their LED 5 times
        DigitalOutput winnerLED;
        if (redCount >= 10) {
            System.out.println("Red Player Wins!");
            winnerLED = redLED;
        } else {
            System.out.println("Green Player Wins!");
            winnerLED = greenLED;
        }

        for (int i = 0; i < 5; i++) {
            winnerLED.setState(true);
            Thread.sleep(250);
            winnerLED.setState(false);
            Thread.sleep(250);
        }

        // Close devices
        redButton.close();
        redLED.close();
        greenButton.close();
        greenLED.close();
    }
}
