//Create a program to find the lease common multiple(LCM) of two numbers.
import java.util.Scanner;

public class Lcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to LCM calculator. ");

        System.out.print("Enter Number 1: ");
        int num1 = sc.nextInt();
        System.out.println("Enter number 2: ");
        int num2 = sc.nextInt();
        
         int Lcm = lcm(num1, num2);
         System.out.println("LCM of "+ num1 + " and " + num2 + " is "+ Lcm);

         
    }



    public static int lcm(int num1, int num2)
    {
        int i = 1;
        while (true)
        {
            int factor = num1 * i;
            if(factor % num2 == 0)
            {
                return factor;
            }
            i++;
            
        }
    }
    
}
