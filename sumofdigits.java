import java.util.Scanner;

public class sumofdigits {

    public static void main(String[] args) {

        System.out.println("Welcome to Sum of Digits Calculator. ");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the digit: ");
        int n = sc.nextInt();
        int a = 0 , sum = 0;

        while(n >= 1 )
        {
            a = n % 10;
            sum = sum + a;
            n = n/10;
        }
        System.out.println(sum);
       
    }
    
}
