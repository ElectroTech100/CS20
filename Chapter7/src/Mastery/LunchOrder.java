package Mastery;
import java.util.Scanner;

import java.text.NumberFormat;

public class LunchOrder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NumberFormat money = NumberFormat.getCurrencyInstance();


        Food hamburger = new Food(1.85, 9.0, 33.0, 1.0);
        Food salad = new Food(2.00, 1.0, 11.0, 5.0);
        Food fries = new Food(1.30, 11.0, 36.0, 4.0);
        Food soda = new Food(0.95, 0, 38.0, 0);

       
        System.out.print("Enter number of burgers: ");
        int numBurgers = input.nextInt();
        System.out.println("Each burger has " + hamburger.getFat() + "g of fat, " + hamburger.getCarbs() + "g of carbs, and " +  hamburger.getFiber() + "g of fiber.\n");
       
        System.out.print("Enter number of salads: ");
        int numSalads = input.nextInt();
        System.out.println("Each salad has " + salad.getFat() + "g of fat, " +  salad.getCarbs() + "g of carbs, and " + salad.getFiber() + "g of fiber.\n");
      
        System.out.print("Enter number of fries: ");
        int numFries = input.nextInt();
        System.out.println("French fries have " + fries.getFat() + "g of fat, " + fries.getCarbs() + "g of carbs, and " + fries.getFiber() + "g of fiber.\n");

        System.out.print("Enter number of sodas: ");
        int numSodas = input.nextInt();
        System.out.println("Each soda has " + soda.getFat() + "g of fat, " +  soda.getCarbs() + "g of carbs, and " + soda.getFiber() + "g of fiber.\n");
       
        double total = (numBurgers * hamburger.getPrice()) +
                       (numSalads * salad.getPrice()) +
                       (numFries * fries.getPrice()) +
                       (numSodas * soda.getPrice());

       
        System.out.println("Your order comes to: " + money.format(total));
        
        input.close();
        
      /*  Enter number of burgers: 2
        Each burger has 9.0g of fat, 33.0g of carbs, and 1.0g of fiber.

        Enter number of salads: 1
        Each salad has 1.0g of fat, 11.0g of carbs, and 5.0g of fiber.

        Enter number of fries: 3
        French fries have 11.0g of fat, 36.0g of carbs, and 4.0g of fiber.

        Enter number of sodas: 3
        Each soda has 0.0g of fat, 38.0g of carbs, and 0.0g of fiber.

        Your order comes to: $12.45
        
        */
    }
}
