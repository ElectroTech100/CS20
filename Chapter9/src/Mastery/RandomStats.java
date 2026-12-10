package Mastery;

import java.util.Random;

public class RandomStats {
	
	    public static void main(String[] args) {
	        int[] counts = new int[10];
	        Random rand = new Random();

	        for (int i = 0; i < 500; i++) {
	           
	            int num = rand.nextInt(10); 
	            counts[num]++;
	        }

	        System.out.println("Number\tOccurrences");
	        for (int i = 0; i < counts.length; i++) {
	            System.out.println(i + "\t" + counts[i]);
	        }
	    }
	}

/*
 * Number	Occurrences
0	59
1	44
2	48
3	37
4	55
5	55
6	47
7	64
8	52
9	39

 */


