import java.util.Scanner;

public class table {
    public static void main(String[] args) {
        
            Scanner sc = new Scanner(System.in);
            System.out.println("Which number Multiplication table , do you want? ");
            int num = sc.nextInt();
            System.out.println("Table for " +num +" is : " );

            for(int i = 1 ; i <= 10; i++)
            {
                int multiply = num *i;
                System.out.println(multiply);
            }

    }
}
