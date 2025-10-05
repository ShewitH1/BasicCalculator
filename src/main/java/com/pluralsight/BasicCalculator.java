package com.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class BasicCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        float answer = 0;

        System.out.printf("Enter the first number:");
        float num1 = scanner.nextFloat();

        System.out.printf("Enter the first number: " );
        float num2 = scanner.nextFloat();

        scanner.nextLine();

        System.out.println("Hello user, pick one: Add (A), " +
                "Subtract (S), Multiply (M), or Divide (D)");

        String option = scanner.nextLine();

        if(option.equalsIgnoreCase("A")) {
            System.out.println("You cant add yet");
        } else if (option.equalsIgnoreCase("S")) {
            System.out.println("You cant subtract");
        } else if (option.equalsIgnoreCase("M")) {
            answer = num1 * num2;
        } else if (option.equalsIgnoreCase("D")) {
            System.out.println("You cant Divide");
        }

        System.out.printf("Here is your answer: %.2f ", answer );
    }
}