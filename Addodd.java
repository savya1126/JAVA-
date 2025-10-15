//create a program to sum all odd numbers from 1 to a specified number N.
import java.util.Scanner;
public class Addodd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        int sum = 0;

        for ( int i = 1 ; i <= n;)
        {
            sum = sum + i;
            i = i + 2;
            
        }
        System.out.println("Sum of all odd number till " + n +" is "+sum);
        
    }
}
