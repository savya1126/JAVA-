 //Create a program to find the lease common multiple(LCM) of two numbers.
 import java.util.Scanner;
 public class gcd {

 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to GCD/HCF calculator. ");

        System.out.print("Enter Number 1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter number 2: ");
        int num2 = sc.nextInt();
        
         int GCD = gcd(num1 , num2);
         System.out.println("LCM of "+ num1 + " and " + num2 + " is "+ GCD);

         
    }

    public static int gcd(int num1, int num2)
    {
       int gcd = 1;
       int i = 2;
       int least = least(num1, num2);

        while(i <= least)
        {
            if(num1 % i == 0 && num2 % i == 0)
            {
                 gcd = i;
            }
            i++;
        }
      
         return gcd;
        
    }

    public static int least(int num1, int num2)
    {
        if(num1 > num2)
        {
            return num1;
        }
        else{
            return num2;
        }
    }
    }

    



