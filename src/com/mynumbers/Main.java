/**
 *  Java program to demonstrate Fibonacci number by index.
 */

package com.mynumbers;

/**
 *  Main class.
 */
public class Main {
    public static void main(String[] args) {

        // Displaying Fibonacci numbers.
        System.out.println(myFibonacci(8)); // Output: 21

        System.out.println(myFibonacci(5)); // Output: 5

        System.out.println(myFibonacci(10)); // Output: 55
    }

    // Method to print Fibonacci numbers.
    public  static int myFibonacci(int number){

        // Array with Fibonacci numbers.
        int[] dp = new int[number + 1];

        // First and second elements.
        dp[0] = 0;
        dp[1] = 1;

        // Iterating through next numbers from 3rd.
        for(int i = 2; i < dp.length; i++){
            dp[i] = dp[i -1] + dp[i - 2];
        }

        return dp[dp.length - 1];
    }
}