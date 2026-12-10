package gs;

//Add Phidgets Library | You added a file called phidget22 when configuring your project. Import gives you access to the Phidgets library code inside that file.
import com.phidget22.*;

public class Lesson3 {
    //Handle Exceptions | Exceptions will happen in your code from time to time. These are caused by unexpected things happening. Make sure you’ve added "throws Exception" to your main method.
    public static void main(String[] args) throws Exception{

        //Create | Create objects for your buttons and LEDs.
        DigitalInput redButton = new DigitalInput();
        DigitalOutput redLED = new DigitalOutput();
        DigitalInput greenButton = new DigitalInput();
        DigitalOutput greenLED = new DigitalOutput();

        //Address | Address your four objects which lets your program know where to find them.
        redButton.setHubPort(5);
        redButton.setIsHubPortDevice(true);
        redLED.setHubPort(1);
        redLED.setIsHubPortDevice(true);
        greenButton.setHubPort(0);
        greenButton.setIsHubPortDevice(true);
        greenLED.setHubPort(4);
        greenLED.setIsHubPortDevice(true);

        //Open | Connect your program to your physical devices.
        redButton.open(1000);
        redLED.open(1000);
        greenButton.open(1000);
        greenLED.open(1000);

        //Count | Create variables to track button states and total presses.
        int totalPresses = 0;
        boolean redPressed = false;
        boolean greenPressed = false;

        //Use your Phidgets | This code will turn on the LED when the matching button is pressed and turns off the LED when the matching button is released. The sleep function slows down the loop so the button state is only checked every 150ms.
        while(true){

            if( redButton.getState()){
                redLED.setState(false);
                redPressed = false;
            } else {
                redLED.setState(true);
                if(!redPressed){
                    totalPresses++;
                    System.out.println("Total Button Presses: " + totalPresses);
                    redPressed = true;
                }
            }

            if(greenButton.getState()){
                greenLED.setState(false);
                greenPressed = false;
            } else {
                greenLED.setState(true);
                if(!greenPressed){
                    totalPresses++;
                    System.out.println("Total Button Presses: " + totalPresses);
                    greenPressed = true;
                }
            }

            Thread.sleep(150);
        }
    }
}

	  