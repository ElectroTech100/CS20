package Mastery;

import java.util.Random;

public class Evenandodds {

    public static void main(String[] args) {
        final int count = 25;
        int[] numbers = new int[count];
        Random rand = new Random();

        
        for (int i = 0; i < numbers.length; i++) { numbers[i] = rand.nextInt(100);
        }
        System.out.println("ODD:");
        for (int num : numbers) {
        	if (num % 2 != 0) { System.out.print(num + " ");
            }
        }
        System.out.println();
        System.out.println("EVEN:");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}






