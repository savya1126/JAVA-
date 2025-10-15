//Create a program to check whether a given number is prime.
import java.util.Scanner;
class Primenum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to prime number checker. ");
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
         if(isPrime(n))
        {
           System.out.println("Prime");
        }
        else{
            System.out.println("Not Prime");
        }
        
    }

    public static boolean isPrime(int num)
    {
        if(num <= 1)
        {
            return false;
        }

        for(int i = 2; i <= Math.sqrt(num); i++)
        {
            if(num % i == 0)
            {
                return false;
            }

        }
        return true;

    }
}