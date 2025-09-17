/*
 * Name: 
 * Purpose: 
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
        
        // Prints max number and the amount of occurences
        System.out.println("\nAmount Invested: $" + investmentAmount + " || APY: " + annualInterestRate + "%");
        System.out.println("Years\t||\tFuture Value");
        for(int i = 1; i <= years; i++){
            System.out.printf("%d\t||\t$%.2f\n", i, futureInvestmentValue(investmentAmount, annualInterestRate, i));
        }
    }

    /*
    * Method Purpose
    * @param datatype name
    * @return datatype name
    * @author
    * @version
    * @throws Exception ...description
    */
    public static double futureInvestmentValue(double investmentAmount, double annualInterestRate, int years){
        return (investmentAmount * (Math.pow((1 + (annualInterestRate/1200)), (years * 12))));
    }
}