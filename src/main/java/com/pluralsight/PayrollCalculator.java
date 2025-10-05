package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        //Step 1
        Scanner scanner = new Scanner((System.in));

        int pay_rate_per_hour = 20;
        int overtime_hours = 5;
        float pay_rate_overtime = 1.5f;

        System.out.printf("Hello new user, please " +
                "enter you name: ");
        String name = scanner.nextLine();

        System.out.printf("How many hours have you worked: ");
        float hours_worked = scanner.nextFloat();

        System.out.println("---------");

        System.out.println("User's name: " + name + " ,User's hour worked: "
                + hours_worked + " ,Users pay rate: " + pay_rate_per_hour);

        System.out.println("---------");

       if(hours_worked <= 40){
           float regular_gross_pay = hours_worked * pay_rate_per_hour;
           System.out.println("Here is your gross pay: " + regular_gross_pay);
       } else{
           float regular_gross_pay2 = hours_worked * pay_rate_per_hour;
           float overtime_calculation = overtime_hours * (pay_rate_overtime * pay_rate_per_hour);
           float overtime_gross_pay = regular_gross_pay2 + overtime_calculation;

           System.out.println("Here is your overtime gross pay: " + overtime_gross_pay);
       }


//        float gross_pay = hours_worked * pay_rate_per_hour;
//
//        System.out.println("Here is your gross pay: " + gross_pay);
//
//        System.out.println("---------");
//
//        float overtime_calculation = overtime_hours * (pay_rate_overtime * pay_rate_per_hour);
//
//        System.out.println("Here is your gross pay after overtime: " + overtime_calculation);








    }
}
