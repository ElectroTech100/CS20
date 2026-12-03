package Mastery;

  import java.util.Scanner;
  import java.util.Random;
        
public class Adder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
      
        
        int score = 0;
        int guess = 0;
        
        while (guess != 999) {

            int num1 = rand.nextInt(21);
            int num2 = rand.nextInt(21);
            int correctAnswer = num1 + num2;
            
            System.out.print(num1 + " + " + num2 + " = ");
            
          
            for (int attempt = 1; attempt <= 3; attempt++) {
                guess = input.nextInt();
                

                if (guess == 999) {
                    break;
                }
                
     
                if (guess == correctAnswer) {
                    if (attempt == 1) {
                        score += 5;
                    } else if (attempt == 2) {
                        score += 3;
                    } else {
                        score += 1;
                    }
                    break; 	
                } else {
                    if (attempt < 3) {
                        System.out.print("Wrong answer. Enter another answer: ");
                    } else {
                        System.out.println("Wrong answer. The correct answer is " + correctAnswer + ".");
                    }
                }
            }
        }
        
        System.out.println("Your score is: " + score);
        input.close();
    }
}


/*
  	8 + 3 = 11
	10 + 19 = 20
	Wrong answer. Enter another answer: 5
	Wrong answer. Enter another answer: 2
	Wrong answer. The correct answer is 29.
	3 + 6 = 999
	Your score is: 5
*/
