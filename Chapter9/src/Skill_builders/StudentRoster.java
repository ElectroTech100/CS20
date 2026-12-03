package Skill_builders;

import java.util.Scanner;

public class StudentRoster {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter the number of students in the class: ");
        int numStudents = input.nextInt();
        input.nextLine(); 


        String[] roster = new String[numStudents];

        
        for (int i = 0; i < roster.length; i++) {
            System.out.print("Enter student " + (i + 1) + "'s name: ");
            roster[i] = input.nextLine();
        }

    
        System.out.println("\nStudent Roster");
        for (String name : roster) {
            System.out.println(name);
        }

        input.close();
    }
}
