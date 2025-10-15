import java.util.Scanner;

public class EqualityPrinter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Equality Printer");
        System.out.println("Please enter 3 number.");
        System.out.print("Number 1: ");
        int x = sc.nextInt();
        System.out.print("Number 2: ");
        int y = sc.nextInt();
        System.out.print("Number 3: ");
        int z = sc.nextInt();

        printEqual(x,y,z);
        
    }
    public static void printEqual(int x, int y, int z)
    {
        if(x < 0 || y < 0 || z < 0)
        {
            System.out.println("Invalid Value.");
        }

        else if(x == y && y == z){
            System.out.println("All numbers are equal.");
        }

        else if(x != y && y != z)
        {
            System.out.println("All numbers are different");
        }

        else{
            System.out.println("Neither all are equal or different.");
        }
    }
    
}
