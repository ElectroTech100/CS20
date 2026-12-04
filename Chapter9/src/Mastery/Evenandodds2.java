package Mastery;

import java.util.Random;

public class Evenandodds2 {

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

/*
 * ODD:
23 19 55 85 65 89 61 83 25 87 61 33 17 57 11 
EVEN:
36 98 64 72 46 80 86 58 64 54 

TEST 2
ODD:
87 39 89 35 1 53 37 85 67 67 57 75 
EVEN:
74 86 84 60 76 22 72 2 10 52 80 84 0 

 */




