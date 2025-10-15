//Write a function that calculates the factorial of a given number.

import java.util.Scanner;
class factorial
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Factorial Calculator. ");
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int fact = 1;
        

        for(int i = n; i >= 1; i--)
        {
            fact = fact *  i;
        }   
        System.out.println("Factorial of " +n+ " is "+ fact);
    }
}