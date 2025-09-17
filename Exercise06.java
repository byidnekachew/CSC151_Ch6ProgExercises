/*
 * Name: Investment Value Calculator
 * Purpose: Calculates the value of an investment at the end of each year and displays a table.
 * Programmer: Biruk Yidnekachew
 * Date: 17 September 2025
 */

import java.util.Scanner;

public class Exercise06  {
    public static void main(String[] args){
        // Declares Scanner object
        Scanner keyboard = new Scanner(System.in);

        // Declare variables
        double investmentAmount;
        double annualInterestRate;
        int years;

        // Assigns value to variables using input
        System.out.print("Enter the amount you plan to invest: ");
        investmentAmount = keyboard.nextDouble();
        System.out.print("Enter your expected annual interest rate: ");
        annualInterestRate = keyboard.nextDouble();
        System.out.print("Enter the amount of years you plan to accrue interest: ");
        years = keyboard.nextInt();
        
        // Returns table of investment values at the end of each year
        System.out.println("\nAmount Invested: $" + investmentAmount + " || APY: " + annualInterestRate + "%");
        System.out.println("Years\t||\tFuture Value");
        for(int i = 1; i <= years; i++){
            System.out.printf("%d\t||\t$%.2f\n", i, futureInvestmentValue(investmentAmount, annualInterestRate, i));
        }
    }

    /**
    * Calculates compound interest
    * @param double investmentAmount
    * @param double annualInterestRate
    * @param int years
    * @return The value of an investment after a certain number of years based on an initial amount and annual interest rate
    * @author Biruk Yidnekachew
    */
    public static double futureInvestmentValue(double investmentAmount, double annualInterestRate, int years){
        return (investmentAmount * (Math.pow((1 + (annualInterestRate/1200)), (years * 12))));
    }
}